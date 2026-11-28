package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.intakeMechanism;
public class intakeCommand {
    // commands for the intake mechanism
    intakeMechanism intake;
    HardwareMap hmap;
    Telemetry localTelemetry;

    public intakeCommand(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;
        this.intake = new intakeMechanism(hardwareMap, telemetry);
    }

    /**
     * Starts the intake
     * @return
     */
    public Command startIntake(){
        return Command.build()
                .setStart(()->{
                    intake.setIntake(0.3);
                })
                .setExecute(()->{intake.periodic();})
                .setDone(()->{
                    return intake.pollenCount() == 4;
                })
                .setEnd(endCondition->{
                    intake.setIntake(0);
                    intake.start();
                })
                .requiring();
    }

    /**
     * Stops the intake from moving
     * @return
     */
    public Command stopIntake(){
        return Command.build()
                .setStart(()->{
                    intake.setIntake(0);
                })
                .setExecute(()->{intake.periodic();})
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }

    /**
     * Spits the intake if anything is to be jammed
     * @return
     */
    public Command spitIntake(){
        return Command.build()
                .setStart(()->{
                    intake.setIntake(-0.5);
                })
                .setExecute(()->{intake.periodic();})
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }
    public Command RaiseFlower() {
        return Command.build()
                .setStart(() -> {
                    intake.getFlower();
                })
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }
    public Command TakeFlower() {
        return Command.build()
                .setStart(() -> {
                    intake.raiseFlower();
                })
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }
    public void periodic() {
        intake.periodic();
    }
}
