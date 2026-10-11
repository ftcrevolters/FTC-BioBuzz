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

    /**
     * starts the motor for shooting
     * @return
     */
    public Command startDeposit(){
        return Command.build()
                .setStart(()->{
                    deposit.setDeposit(0.5);
                })
                .setExecute(()->{deposit.start();})

                .requiring();
    }

    /**
     * Starts shooting command
     * @return
     */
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

    /**
     * Stop shooting command
     * @return
     */
    public Command endShoot() {
        return Command.build()
                .setStart(() -> {
                    deposit.setDeposit(0);

                })
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }
}
