package org.firstinspires.ftc.teamcode.sensors;

import static dev.nextftc.robot.DriverStationTelemetry.telemetry;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.EndCondition;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.sensors.NextDigitalSensor;

public class myLimitSwitch {
    NextDigitalSensor LimitSwitch;
    public myLimitSwitch(){
        LimitSwitch = new NextDigitalSensor("myLimitSwitch");
    }
    boolean raw = LimitSwitch.getRawState();
    public Command raiseArm(double target) {
        return Command.build()
                .setStart(() -> {})
                .setExecute(() -> {if (LimitSwitch.isTriggered()) {
                    telemetry.addLine(LimitSwitch.debug());
                }})
                .setDone(() -> {return true;})

                .setEnd(endCondition -> {})
                .requiring(LimitSwitch);

    }

}
