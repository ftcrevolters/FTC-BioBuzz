package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.depositMechanism;
import org.firstinspires.ftc.teamcode.subsystems.intakeMechanism;

public class depositCommand  {
    //commands for deposit mechanism
    depositMechanism deposit;

    HardwareMap hmap;
    Telemetry localTelemetry;
    public depositCommand(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;
        this.deposit = new depositMechanism(hardwareMap, telemetry);
    }

    /**
     * starts the motor for shooting
     * @return
     */
    public Command startDeposit() {
        return Command.build()
                .setStart(() -> deposit.setDeposit(-1.0))
                .setExecute(() -> deposit.setDeposit(-0.95))   // only if depositMechanism has periodic()
                .setDone(() -> true)                    // or a "at speed" check, see below
                .requiring();
    }

    /**
     * Starts shooting command
     * @return
     */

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