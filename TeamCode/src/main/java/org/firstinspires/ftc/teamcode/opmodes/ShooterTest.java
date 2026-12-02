package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name = "Manual PID with Ticks")
public class ShooterTest extends LinearOpMode {

    private DcMotorEx flywheelMotor;
    private DcMotorEx transferMotor1;
    private ElapsedTime timer = new ElapsedTime();

    @Override
    public void runOpMode() {
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "depositMotor");

        flywheelMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flywheelMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        flywheelMotor.setDirection(DcMotor.Direction.FORWARD);

        transferMotor1 = hardwareMap.get(DcMotorEx.class, "transferMotor");
        transferMotor1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        transferMotor1.setDirection(DcMotorSimple.Direction.REVERSE);

        // --- MANUAL PID COEFFICIENTS (Tuned for Ticks/Sec) ---
        // Since error values in ticks/sec are much larger than RPM,
        // these gains are scaled down to prevent motor power from instantly maxing out.
        double Kp = 0.0001;
        double Ki = 0.00001;
        double Kd = 0.000001;
        double Kf = 0.0005; // Feedforward helps push the motor toward the target speed

        double previousError = 0;
        double integral = 0;
        double targetVelocity = 1650;

        waitForStart();
        timer.reset();

        int lastPosition = flywheelMotor.getCurrentPosition();

        while (opModeIsActive()) {
            double dt = timer.seconds();
            timer.reset();

            int currentPosition = flywheelMotor.getCurrentPosition();

            // 1. Calculate actual velocity in ticks per second
            double actualVelocity = (currentPosition - lastPosition) / (dt > 0 ? dt : 0.001);
            lastPosition = currentPosition;

            // 2. Set target velocity in ticks per second
            // (Adjust this based on your motor's max speed, e.g., 3000 to 5000 ticks/sec to start)
            if(gamepad1.dpadDownWasPressed()){
                targetVelocity = targetVelocity - 50;
            }else if(gamepad1.dpadUpWasPressed()){
                targetVelocity = targetVelocity + 50;
            }

            if(gamepad1.right_trigger > 0.1){
                transferMotor1.setPower(0.7);
            }


            // --- MANUAL PID CALCULATION ---
            double error = targetVelocity - actualVelocity;
            integral += error * dt;
            double derivative = (dt > 0) ? (error - previousError) / dt : 0;
            previousError = error;

            // Compute motor power output (-1.0 to 1.0)
            double pidOutput = (Kp * error) + (Ki * integral) + (Kd * derivative) + (Kf * targetVelocity);

            // Clamp power between -1.0 and 1.0
            pidOutput = Math.max(-1.0, Math.min(1.0, pidOutput));

            flywheelMotor.setPower(pidOutput);

            // Telemetry to monitor ticks/sec performance
            telemetry.addData("Encoder Ticks", currentPosition);
            telemetry.addData("Target Velocity (ticks/sec)", targetVelocity);
            telemetry.addData("Actual Velocity (ticks/sec)", actualVelocity);
            telemetry.addData("Error", error);
            telemetry.addData("Motor Power", pidOutput);
            telemetry.update(); // Note: check your update spelling if needed, using telemetry.update();
            telemetry.update();
        }
    }
}