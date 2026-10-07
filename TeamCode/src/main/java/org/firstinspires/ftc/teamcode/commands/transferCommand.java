package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.subsystems.depositMechanism;
import org.firstinspires.ftc.teamcode.subsystems.transferMechanism;

public class transferCommand {
    //commands for deposit mechanism
    transferMechanism transfer;

    public transferCommand(depositMechanism deposit) {
        this.transfer = transfer;

    }
    public Command startShoot(){
        return Command.build()
                .setStart(()->{
                    transfer.start();

                })
                .setExecute(()->{transfer.start();})
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }
    public Command endShoot() {
        return Command.build()
                .setStart(() -> {
                    transfer.endShoot();
                })
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }
}

