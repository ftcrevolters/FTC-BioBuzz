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
    public Command startTransfer() {
        return Command.build()
                .setStart(() -> transfer.startTransfer())
                .setDone(() -> true)
                .requiring();
    }

    public Command reverseTransfer() {
        return Command.build()
                .setStart(() -> transfer.reverseTransfer())
                .setDone(() -> true)
                .requiring();
    }
    public Command stopTransfer() {
        return Command.build()
                .setStart(() -> transfer.stopTransfer())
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