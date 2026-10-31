package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.robot.Robot;

@TeleOp (name="Basic: Iterative OpMode", group="Iterative OpMode")
public class teleop extends OpMode {

    DcMotor intakeMotor;
    @Override
    public void init() {
        intakeMotor = hardwareMap.get(DcMotor.class, "intake");
    }

    @Override
    public void start() {
        //robot.intake.on().schedule();

    }

    @Override
    public void loop() {
           intakeMotor.setPower(gamepad1.left_stick_y);
        }
    }
