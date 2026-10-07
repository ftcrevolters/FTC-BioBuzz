package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;

import org.firstinspires.ftc.teamcode.subsystems.depositMechanism;

public class depositCommand  {
    //commands for deposit mechanism
    depositMechanism deposit;

    public depositCommand(depositMechanism deposit){
        this.deposit = deposit;
    }
    public Command startDeposit(){
        return Command.build()
                .setStart(()->{
                    deposit.setDeposit(0.5);
                })
                .setExecute(()->{deposit.start();})

                .requiring();
    }
    public Command startShoot(){
        return Command.build()
                .setStart(()->{
                    //transfer.setTransfer(0.5);
                   // transfer.start();

                })
                .setExecute(()->{deposit.start();})
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }

    public Command endShoot() {
        return Command.build()
                .setStart(() -> {
                    deposit.setDeposit(0);
                    deposit.endShoot();
                })
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }
}
