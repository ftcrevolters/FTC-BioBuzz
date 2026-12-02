package org.firstinspires.ftc.teamcode.opmodes;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.ServoImpl;
import com.qualcomm.robotcore.hardware.ServoImplEx;

import org.firstinspires.ftc.teamcode.robot.Robot;

@TeleOp(name="test Servo", group = "TeleOp")
public class testServo extends OpMode {
    private Robot robot;
    ServoImplEx servo;
    double pos = 0;

    @Override
    public void init() {
        servo = hardwareMap.get(ServoImplEx.class, "transferServo");

    }

    public void loop() {
        if ((gamepad1.b)){
            pos = 0;
        }
        if(gamepad1.a){
            pos = 1;
        }

        if(gamepad1.rightBumperWasReleased()){
            pos = pos + 0.1;
        }
        if(gamepad1.leftBumperWasReleased()){
            pos = pos - 0.1;
        }

        servo.setPosition(pos);

        telemetry.addData("Servo Pos", servo.getPosition());
        telemetry.update();
    }
}
