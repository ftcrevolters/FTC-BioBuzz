package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "Shooter Test")
public class ShooterTest extends LinearOpMode {

    private DcMotorEx flywheelMotor;

    @Override
    public void runOpMode() {
        // 1. Map the motor from your robot configuration
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheel");

        // 2. Set the motor to use encoders for velocity control
        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor.setDirection(DcMotor.Direction.FORWARD);

        // 3. Set custom PIDF coefficients for your flywheel
        // NOTE: Adjust these values (P, I, D, F) for your specific motor and gear ratio.
        // F is typically calculated as: 32767 / max_ticks_per_second
        double p = 15.0;
        double i = 3.0;
        double d = 0.0;
        double f = 14.5;
        flywheelMotor.setVelocityPIDFCoefficients(p, i, d, f);

        waitForStart();

        while (opModeIsActive()) {
            double robotX = 48.0;
            double robotY = 72.0;
            ShooterCalculator.HiveTarget alliance = ShooterCalculator.HiveTarget.HIVE_1;

            double[] target = ShooterCalculator.getTargetCoordinates(alliance);
            double distance = Math.hypot(target[0] - robotX, target[1] - robotY);
            double targetVelocity = ShooterCalculator.calculateFlywheelVelocity(distance);

            // 4. Send velocity — the hardware hub handles the PID loop using the encoder
            flywheelMotor.setVelocity(targetVelocity);

            // Telemetry to tune and monitor performance
            telemetry.addData("Distance to Hive", distance);
            telemetry.addData("Target Velocity", targetVelocity);
            telemetry.addData("Actual Velocity", flywheelMotor.getVelocity());
            telemetry.addData("Error", targetVelocity - flywheelMotor.getVelocity());
            telemetry.update();
        }
    }
}