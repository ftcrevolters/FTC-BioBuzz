package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.intakeMechanism;
public class intakeCommand {
    // commands for the intake mechanism
    intakeMechanism intake;
    public intakeCommand(intakeMechanism intake)
    {
     this.intake = intake;
    }
    public Command startIntake(){
        return Command.build()
                .setStart(()->{
                    intake.setIntake(0.5);
                })
                .setExecute(()->{intake.start();})
                .setDone(()->{
                    return intake.pollenCount() == 4;
                })
                .setEnd(endCondition->{
                    intake.setIntake(0);
                    intake.start();
                })
                .requiring();
    }

    public Command stopIntake(){
        return Command.build()
                .setStart(()->{
                    intake.setIntake(0);
                })
                .setExecute(()->{intake.start();})
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }

    public Command spitIntake(){
        return Command.build()
                .setStart(()->{
                    intake.setIntake(-0.5);
                })
                .setExecute(()->{intake.start();})
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }
}
