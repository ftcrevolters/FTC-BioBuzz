package org.firstinspires.ftc.teamcode.commands;

import static com.pedropathing.ivy.commands.Commands.instant;

import android.view.WindowContentFrameStats;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.opmodes.ShooterCalculator;
import org.firstinspires.ftc.teamcode.subsystems.depositMechanism;


public class depositCommand {
    // commands for deposit mechanism
    depositMechanism deposit;
    ShooterCalculator shootCalc;
    HardwareMap hmap;
    Telemetry localTelemetry;

    //Command turnRelative = new TurnCommand(follower, 45.0, true, AngleUnit.DEGREES);

    public depositCommand(HardwareMap hardwareMap, Telemetry telemetry) {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;
        this.deposit = new depositMechanism(hardwareMap, telemetry);
    }

    /** Starts the motor for shooting */
    public Command startDeposit(double power) {
        return Command.build()
                .setStart(() -> deposit.setDepositPower(power))
                .setExecute(() -> deposit.periodic())
                .setDone(() -> true)
                .requiring();
    }

    public Command setDepostPower(double power)
    {
        return instant(() -> deposit.setDepositPower(power));
    }

    /** Stop shooting command */
    public Command idleDeposit()
    {

        return Command.build()
                .setStart(() -> deposit.setDepositPower(-0.5))
                .setExecute(() -> deposit.periodic())
                .setDone(() -> true)
                .requiring();
    }
    public void periodic()
    {
        deposit.periodic();
    }
}