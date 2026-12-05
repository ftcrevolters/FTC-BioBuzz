package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.transferMechanism;

public class transferCommand {
    // commands for transfer mechanism
    private final transferMechanism transfer;

    public transferCommand(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.transfer = new transferMechanism(hardwareMap, telemetry);
    }

    /**
     * Starts sending pollen/nectar to the deposit and finishes immediately,
     * leaving the transfer running until endShoot() is run.
     */
    public Command startShoot() {
        return Command.build()
                .setStart(() -> transfer.start())
                .setDone(() -> true)
                .requiring();
    }

    /**
     * Stops sending pollen/nectar to the deposit.
     */
    public Command endShoot() {
        return Command.build()
                .setStart(() -> transfer.endShoot())
                .setDone(() -> true)
                .requiring();
    }
    public Command block() {
        return Command.build()
                .setStart(() -> transfer.block())
                .setDone(() -> true)
                .requiring();
    }
    public Command unblock() {
        return Command.build()
                .setStart(() -> transfer.unblock())
                .setDone(() -> true)
                .requiring();
    }
}