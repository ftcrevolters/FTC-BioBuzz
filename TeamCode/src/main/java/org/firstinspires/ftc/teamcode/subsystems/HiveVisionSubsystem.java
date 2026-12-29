package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import java.util.List;

/**
 * Limelight 3A test OpMode.
 *
 *  Pipeline 0 (AprilTags)  -> field pose (X, Y, Yaw) from getBotpose()
 *  Pipeline 1 (Color Blob) -> hive tip check -> shoot permission
 *
 * Controls:
 *  A             -> switch to Pipeline 0 (AprilTags)
 *  B             -> switch to Pipeline 1 (Hive Tip Check)
 *  Right Trigger -> simulated shoot command (only "shoots" if canShoot == true)
 *
 * NOTE: The Limelight runs ONE pipeline at a time, so canShoot is only
 * meaningful while Pipeline 1 is active.
 *
 * NOTE: For corner data to be available, turn on corner output (Output tab)
 * for the Color pipeline in the Limelight web UI.
 */
public class HiveVisionSubsystem {

    // =====================================================================
    // TUNING CONSTANTS - CHANGE THESE ON THE FIELD
    // =====================================================================

    /** Hardware map name of the Limelight (must match your Robot Config). */
    static final String LIMELIGHT_NAME = "limelight";

    /** Pipeline index for AprilTag localization. */
    static final int PIPELINE_APRILTAG = 0;

    /** Pipeline index for the hive color blob. */
    static final int PIPELINE_HIVE = 1;

    private Telemetry telemetry;

    /**
     * Height / Width ratio that separates UPRIGHT from TIPPED.
     *   ratio >= this value -> UPRIGHT (canShoot = true)
     *   ratio <  this value -> TIPPED  (canShoot = false)
     *
     * HOW TO TUNE: Watch the "Aspect Ratio" telemetry with the hive upright,
     * then tipped. Set this halfway between the two readings.
     * (1.0 = a perfectly square bounding box. Placeholder value - measure it!)
     */
    static final double UPRIGHT_ASPECT_RATIO_THRESHOLD = 2.812;

    /**
     * Minimum blob area (percent of the camera image, 0-100) to count as the hive.
     * Anything smaller is treated as noise -> NONE (canShoot = false).
     * HOW TO TUNE: Watch "Target Area" telemetry at your normal shooting
     * distance, then set this just below that value.
     */
    static final double MIN_TARGET_AREA = 0.0;

    /** Right trigger must exceed this to count as "shoot" being held. */
    static final double SHOOT_TRIGGER_THRESHOLD = 0.5;

    /** How often the Limelight sends data to the Control Hub (Hz, max 250). */
    static final int POLL_RATE_HZ = 100;

    /** Set to false to hide the "DBG" lines once everything works. */
    static final boolean SHOW_DEBUG = true;

    // =====================================================================

    private enum HiveState { UPRIGHT, TIPPED, NONE }

    private Limelight3A limelight;
    private int currentPipeline = PIPELINE_APRILTAG;

    // Hive tip-check outputs (shown on telemetry for calibration)
    private HiveState hiveState = HiveState.NONE;
    private boolean canShoot = false;
    private double hiveWidth = 0;
    private double hiveHeight = 0;
    private double hiveRatio = 0;
    private double hiveArea = 0;

    private int tagID =0;

    public  HiveVisionSubsystem(HardwareMap hardwareMap, Telemetry telemetry) {
        limelight = hardwareMap.get(Limelight3A.class, LIMELIGHT_NAME);
        limelight.setPollRateHz(POLL_RATE_HZ);
        limelight.pipelineSwitch(currentPipeline);
        limelight.start(); // required before getLatestResult() returns anything
        limelight.pipelineSwitch(PIPELINE_HIVE);
        this.telemetry = telemetry;
        telemetry.addLine("Limelight initialized.");
        telemetry.addLine("A = AprilTag pipeline | B = Hive pipeline");
        telemetry.addLine("Hold Right Trigger = simulate shoot");
        telemetry.update();
    }

    public HiveState getHive()
    {
        hiveState = HiveState.NONE;
        hiveWidth = 0;
        hiveHeight = 0;
        hiveRatio = 0;
        hiveArea = 0;
        tagID = 0;

        // ---- Read the latest result ----
        LLResult result = limelight.getLatestResult();
        boolean resultOk = (result != null && result.isValid());

        if (!resultOk) {
            return HiveState.NONE;
        }

       updateHiveDetection(result);
       // addHiveTelemetry();
       return hiveState;
    }

    public void stopCamera()
    {
        limelight.stop();
    }


    // =====================================================================
    // PIPELINE 1: HIVE TIP DETECTION
    // =====================================================================
    private void updateHiveDetection(LLResult result) {

        List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
        for (LLResultTypes.FiducialResult fiducial : fiducials) {
            int id = fiducial.getFiducialId();              // AprilTag ID
            String family = fiducial.getFamily();           // Tag family (e.g., 36h11)
            double tx = fiducial.getTargetXDegrees();       // Horizontal offset (deg)
            double ty = fiducial.getTargetYDegrees();       // Vertical offset (deg)
            double ta = fiducial.getTargetArea();           // Target area (%)
            }


        List<LLResultTypes.ColorResult> blobs = result.getColorResults();
        if (blobs == null || blobs.isEmpty()) {
            debugStage("returned: no color blobs");
            return;
        }

        // Use the largest blob that has corner data, in case there is noise
        LLResultTypes.ColorResult best = null;
        for (LLResultTypes.ColorResult blob : blobs) {
            List<List<Double>> corners = blob.getTargetCorners();
            if (corners == null || corners.isEmpty()) continue;
            if (best == null || blob.getTargetArea() > best.getTargetArea()) {
                best = blob;
            }
        }
        if (best == null) {
            debugStage("returned: blobs found but no corners");
            return; // blobs found but no corners (is corner output enabled?)
        }

        // Bounding box from corner pixels (min/max, so it also works if the
        // blob's rotated rectangle is slightly skewed)
        double minX = Double.MAX_VALUE, maxX = -Double.MAX_VALUE;
        double minY = Double.MAX_VALUE, maxY = -Double.MAX_VALUE;

        for (List<Double> corner : best.getTargetCorners()) {
            if (corner == null || corner.size() < 2) continue;
            double cx = corner.get(0);
            double cy = corner.get(1);
            minX = Math.min(minX, cx);
            maxX = Math.max(maxX, cx);
            minY = Math.min(minY, cy);
            maxY = Math.max(maxY, cy);
        }

        hiveWidth = maxX - minX;
        hiveHeight = maxY - minY;

        if (hiveWidth <= 0 || hiveHeight <= 0) {
            hiveWidth = 0;
            hiveHeight = 0;
            debugStage("returned: bad corner data (width/height <= 0)");
            return; // bad corner data
        }

        hiveRatio = hiveWidth / hiveHeight;

        if (hiveRatio >= UPRIGHT_ASPECT_RATIO_THRESHOLD) {
            hiveState = HiveState.UPRIGHT;
            canShoot = true;
        } else {
            hiveState = HiveState.TIPPED;
            canShoot = false;
        }
    }

    private void debugStage(String message) {
        if (SHOW_DEBUG) {
            telemetry.addData("DBG stage", message);
        }
    }

    private void addHiveTelemetry() {
        telemetry.addLine("--- HIVE TIP CHECK (tuning) ---");
        telemetry.addData("Width (px)", "%.1f", hiveWidth);
        telemetry.addData("Height (px)", "%.1f", hiveHeight);
        telemetry.addData("Aspect Ratio (H/W)", "%.3f", hiveRatio);
        telemetry.addData("Target Area (%)", "%.3f", hiveArea);
        telemetry.addData("Threshold (ratio)", "%.3f", UPRIGHT_ASPECT_RATIO_THRESHOLD);
        telemetry.addData("Min Area", "%.3f", MIN_TARGET_AREA);
        telemetry.addData("Hive State", hiveState);
        telemetry.addData("canShoot", canShoot);
    }
}