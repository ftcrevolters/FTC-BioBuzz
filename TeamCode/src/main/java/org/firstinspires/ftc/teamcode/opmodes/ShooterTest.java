package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name = "Manual PID with RPM Conversion")
public class ShooterTest extends LinearOpMode {

    private DcMotorEx flywheelMotor;
    private ElapsedTime timer = new ElapsedTime();

    @Override
    public void runOpMode() {
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "depositMotor");

        flywheelMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flywheelMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        flywheelMotor.setDirection(DcMotor.Direction.FORWARD);

        // --- MOTOR & GEARBOX CONSTANTS ---
        // Change this to match your motor's exact encoder ticks per revolution (CPR)
        // Example: GoBILDA 5202 series planetary motors typically have ~537.7 ticks/rev
        final double TICKS_PER_REV = 537.7;

        // Manual PID Coefficients (tuned for RPM instead of ticks/sec)
        double Kp = 0.005;
        double Ki = 0.001;
        double Kd = 0.0001;
        double Kf = 0.0008;

        double previousError = 0;
        double integral = 0;

        waitForStart();
        timer.reset();

        int lastPosition = flywheelMotor.getCurrentPosition();

        while (opModeIsActive()) {
            double dt = timer.seconds();
            timer.reset();

            int currentPosition = flywheelMotor.getCurrentPosition();

            // 1. Calculate ticks per second
            double ticksPerSec = (currentPosition - lastPosition) / (dt > 0 ? dt : 0.001);
            lastPosition = currentPosition;

            // 2. Convert ticks/sec to Revolutions Per Minute (RPM)
            // (Ticks / Sec) * (60 Sec / 1 Min) / (Ticks / Rev) = RPM
            double actualRPM = (ticksPerSec * 60.0) / TICKS_PER_REV;

            // Target RPM (e.g., target speed of 3000 RPM)
            double targetRPM = 3000.0;

            // --- MANUAL PID CALCULATION USING RPM ---
            double error = targetRPM - actualRPM;
            integral += error * dt;
            double derivative = (dt > 0) ? (error - previousError) / dt : 0;
            previousError = error;

            double pidOutput = (Kp * error) + (Ki * integral) + (Kd * derivative) + (Kf * targetRPM);
            pidOutput = Math.max(-1.0, Math.min(1.0, pidOutput));

            flywheelMotor.setPower(pidOutput);

            // Telemetry showing RPM instead of raw ticks
            telemetry.addData("Encoder Ticks", currentPosition);
            telemetry.addData("Target RPM", targetRPM);
            telemetry.addData("Actual RPM", actualRPM);
            telemetry.addData("RPM Error", error);
            telemetry.addData("Motor Power", pidOutput);
            telemetry.update();
        }
    }
}