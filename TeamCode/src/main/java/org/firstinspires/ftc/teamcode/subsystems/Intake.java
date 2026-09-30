package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;

import android.view.Display;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.robot.Robot;

public class Intake {
    DcMotor motor;
    Mode mode = Mode.OFF;
    double power = 1;
    double off = 0;
    double reverse = -1;
    Telemetry telemetry;

    public Intake(Robot robot){
        motor = robot.hardwaremap.get(DcMotor.class, "motor");
        this.telemetry = robot.telemetry;


    }

    public Command on(){
        return instant(() -> mode = Mode.ON).requiring(motor);
    }

    public Command off(){
        return instant(() -> mode=Mode.OFF).requiring(motor);
    }
    public Command reverse(){
        return instant(() -> mode=Mode.REVERSE).requiring(motor);
    }
    public Command periodic(){
        return infinite(() -> {
            switch (mode){
                case ON:
                    motor.setPower(power);
                    break;
                case OFF:
                    motor.setPower(off);
                    break;
                case REVERSE:
                    motor.setPower(reverse);
                    break;
            }

            telemetry.addData("Power:" , motor.getPower());
        });
    }
    enum Mode{
        ON,
        OFF,
        REVERSE,

    }
}
