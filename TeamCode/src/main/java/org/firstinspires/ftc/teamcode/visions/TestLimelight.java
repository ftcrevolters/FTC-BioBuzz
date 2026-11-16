package org.firstinspires.ftc.teamcode.visions;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Pollen Detection Limelight")
public class TestLimelight extends LinearOpMode {

    private Limelight3A limelight;

    // CHANGE THESE TO MATCH YOUR CAMERA MOUNTING
    private static final int PIPELINE = 1;

    // Camera height above the floor, in inches
    private static final double CAMERA_HEIGHT = 11.2549433071;

    // Height of the center of the pollen, in inches
    private static final double POLLEN_CENTER_HEIGHT = 1.4;

    // Camera angle pointing DOWN from horizontal
    private static final double CAMERA_ANGLE = 90.0;

    @Override
    public void runOpMode() {

        // Connect to Limelight
        limelight = hardwareMap.get(
                Limelight3A.class, "limelight"
        );

        limelight.setPollRateHz(100);

        // Select pollen detection pipeline
        limelight.pipelineSwitch(PIPELINE);

        limelight.start();

        telemetry.addLine("Limelight initialized");
        telemetry.addLine("Waiting for start...");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            LLResult result = limelight.getLatestResult();

            if (result != null && result.isValid()) {

                // Vertical angle to the target
                double ty = result.getTy();

                // Horizontal angle to the target
                double tx = result.getTx();

                // Calculate distance
                double distance = calculateDistance(ty);

                telemetry.addData("Pollen", "DETECTED");
                telemetry.addData("Horizontal Angle", "%.2f", tx);
                telemetry.addData("Vertical Angle", "%.2f", ty);
                telemetry.addData("Distance (inches)", "%.2f", distance);
                telemetry.addData("Distance (cm)", "%.2f",
                        distance * 2.54);

            } else {

                telemetry.addData("Pollen", "NOT DETECTED");
                telemetry.addData("Distance", "Unknown");
            }

            telemetry.update();
        }

        limelight.stop();
    }

    // Calculate horizontal distance using camera angle
    private double calculateDistance(double ty) {

        double angle = Math.toRadians(CAMERA_ANGLE + ty);

        double heightDifference =
                CAMERA_HEIGHT - POLLEN_CENTER_HEIGHT;

        if (angle <= 0 || angle >= Math.PI / 2) {
            return -1;
        }


        double hypo = heightDifference / Math.tan(angle);

        return hypo * Math.sin(angle);
    }
}
