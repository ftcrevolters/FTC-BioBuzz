package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.depositMechanism;

public class depositCommand {
    // commands for deposit mechanism
    depositMechanism deposit;
    //Command turnRelative = new TurnCommand(follower, 45.0, true, AngleUnit.DEGREES);

    public depositCommand(HardwareMap hardwareMap, Telemetry telemetry) {
        this.deposit = new depositMechanism(hardwareMap, telemetry);
    }

    /**
     * Starts the motor for shooting
     */
    public Command startDeposit(double velocity) {
        return Command.build()
                .setStart(() -> deposit.setDepositVelocity(velocity))
                .setExecute(() -> deposit.periodic())
                .setDone(() -> true)
                .requiring();
    }

    public void periodic() {
        deposit.periodic();
    }

    public double getVelocity() {
        return deposit.getVelocity();
    }

}