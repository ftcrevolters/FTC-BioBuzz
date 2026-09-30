package org.firstinspires.ftc.teamcode.sensors;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

import java.util.List;

/**
 * Limelight 3A helper for BIOBUZZ (2026-27).
 *
 * Expected Limelight pipelines (configure at http://limelight.local:5801):
 *   Pipeline 0 - Color: POLLEN      (yellow, ~2.8 in ball)
 *   Pipeline 1 - Color: RED NECTAR  (red,    ~3.6 in ball)
 *   Pipeline 2 - Color: BLUE NECTAR (blue,   ~3.6 in ball)
 *
 * A robot may only handle its own alliance's NECTAR, so the detector
 * only ever looks for the nectar color that matches the alliance you pass in.
 */
public class GameElementDetector {


    public enum Alliance { RED, BLUE }

    public enum Target {
        POLLEN(0, 1.4),        // pipeline index, ball radius (in)
        RED_NECTAR(1, 1.8),
        BLUE_NECTAR(2, 1.8);

        public final int pipeline;
        public final double radiusIn;

        Target(int pipeline, double radiusIn) {
            this.pipeline = pipeline;
            this.radiusIn = radiusIn;
        }
    }

    /** Simple immutable detection result. */
    public static class Detection {
        public final Target target;
        public final double txDeg;       // + = right of crosshair
        public final double tyDeg;       // + = above crosshair
        public final double areaPct;     // % of image
        public final double distanceIn;  // estimated floor distance, NaN if unknown

        Detection(Target target, double txDeg, double tyDeg, double areaPct, double distanceIn) {
            this.target = target;
            this.txDeg = txDeg;
            this.tyDeg = tyDeg;
            this.areaPct = areaPct;
            this.distanceIn = distanceIn;
        }
    }

    // ---- Tune these to your robot ----
    public static double CAMERA_HEIGHT_IN = 8.0;       // lens height above floor
    public static double CAMERA_PITCH_DEG = -20.0;     // negative = tilted down
    public static double MIN_AREA_PCT = 0.15;          // reject specks / noise
    public static long MAX_STALENESS_MS = 100;         // ignore old frames

    private final Limelight3A limelight;
    private final Alliance alliance;
    private Target currentTarget;

    public GameElementDetector(HardwareMap hardwareMap, String deviceName, Alliance alliance) {
        this.limelight = hardwareMap.get(Limelight3A.class, deviceName);
        this.alliance = alliance;
        limelight.setPollRateHz(100);
        setTarget(Target.POLLEN);
    }

    public void start() { limelight.start(); }

    public void stop() { limelight.stop(); }

    /** The nectar color this robot is allowed to handle. */
    public Target allianceNectar(Alliance red) {
        return alliance == Alliance.RED ? Target.RED_NECTAR : Target.BLUE_NECTAR;
    }

    /** Switch the Limelight to the pipeline for the given element. */
    public void setTarget(Target target) {
        if (target != currentTarget) {
            limelight.pipelineSwitch(target.pipeline);
            currentTarget = target;
        }
    }

    public Target getTarget() { return currentTarget; }

    /**
     * Returns the best (largest) detection for the current target, or null.
     * Call once per loop. Returns null for a few frames right after a
     * pipeline switch until the Limelight reports the new pipeline.
     */
    public Detection getBestDetection() {
        LLResult result = limelight.getLatestResult();
        if (result == null || !result.isValid()) return null;
        if (result.getPipelineIndex() != currentTarget.pipeline) return null;
        if (result.getStaleness() > MAX_STALENESS_MS) return null;

        List<LLResultTypes.ColorResult> blobs = result.getColorResults();
        LLResultTypes.ColorResult best = null;
        if (blobs != null) {
            for (LLResultTypes.ColorResult blob : blobs) {
                if (blob.getTargetArea() < MIN_AREA_PCT) continue;
                if (best == null || blob.getTargetArea() > best.getTargetArea()) best = blob;
            }
        }

        double tx, ty, ta;
        if (best != null) {
            tx = best.getTargetXDegrees();
            ty = best.getTargetYDegrees();
            ta = best.getTargetArea();
        } else {
            // Fall back to the primary target if the color list is empty
            if (result.getTa() < MIN_AREA_PCT) return null;
            tx = result.getTx();
            ty = result.getTy();
            ta = result.getTa();
        }

        return new Detection(currentTarget, tx, ty, ta, estimateDistance(ty, currentTarget));
    }

    // ------------------------------------------------------------------
    // Higher-level API: call update() once per loop, then query freely.
    // Nothing here moves the robot; callers decide what to do.
    // ------------------------------------------------------------------

    private Detection latest;

    /** Refresh the cached detection. Call exactly once per loop. */
    public Detection update() {
        latest = getBestDetection();
        return latest;
    }

    /** Most recent detection from update(), or null. */
    public Detection getLatest() { return latest; }

    public boolean hasTarget() { return latest != null; }

    /** Horizontal angle to the target in degrees, or NaN if none. */
    public double getTxDeg() { return latest != null ? latest.txDeg : Double.NaN; }

    /** Estimated floor distance in inches, or NaN if none/unknown. */
    public double getDistanceIn() { return latest != null ? latest.distanceIn : Double.NaN; }

    /** True if a target is seen and within the given angular tolerance. */
    public boolean isAligned(double toleranceDeg) {
        return latest != null && Math.abs(latest.txDeg) <= toleranceDeg;
    }

    /**
     * Suggested turn power (-maxPower..maxPower) to face the target.
     * Returns 0 if no target or already within the deadband.
     * Positive = turn right (matches tx sign); flip the sign in the
     * caller if your drivetrain uses the opposite convention.
     */
    public double getTurnCorrection(double kP, double maxPower, double deadbandDeg) {
        if (latest == null || Math.abs(latest.txDeg) <= deadbandDeg) return 0.0;
        double power = latest.txDeg * kP;
        return Math.max(-maxPower, Math.min(maxPower, power));
    }

    /** Pinhole-style floor distance from vertical angle to the ball's center. */
    private double estimateDistance(double tyDeg, Target target) {
        double angleRad = Math.toRadians(CAMERA_PITCH_DEG + tyDeg);
        if (angleRad >= -1e-3) return Double.NaN; // at/above horizon: can't solve
        return (target.radiusIn - CAMERA_HEIGHT_IN) / Math.tan(angleRad);
    }
}