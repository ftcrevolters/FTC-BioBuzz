package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.opmodes.ShooterCalculator;

@TeleOp(name = "Shooter Test")
public class ShooterTest extends LinearOpMode {

    // Declare your motor
    private DcMotorEx flywheelMotor;

    @Override
    public void runOpMode() {
        // 1. Map the motor from your robot configuration
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheel");

        // 2. Set the motor to use encoders for velocity control
        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Optional: Set motor direction if it spins backward
        flywheelMotor.setDirection(DcMotor.Direction.FORWARD);

        waitForStart();

        while (opModeIsActive()) {
            // Pretend we get these from your odometry or localization system
            double robotX = 48.0;
            double robotY = 72.0;
            ShooterCalculator.HiveTarget alliance = ShooterCalculator.HiveTarget.HIVE_1;

            // Get target coordinates based on alliance
            double[] target = ShooterCalculator.getTargetCoordinates(alliance);

            // Calculate distance to hive
            double distance = Math.hypot(target[0] - robotX, target[1] - robotY);

            // Calculate the required flywheel speed
            double targetVelocity = ShooterCalculator.calculateFlywheelVelocity(distance);

            // 3. Send the velocity to the motor!
            flywheelMotor.setVelocity(targetVelocity);

            // Send telemetry to Driver Station to check your values
            telemetry.addData("Distance to Hive", distance);
            telemetry.addData("Target Velocity", targetVelocity);
            telemetry.addData("Actual Velocity", flywheelMotor.getVelocity());
            telemetry.update();
        }
    }
}