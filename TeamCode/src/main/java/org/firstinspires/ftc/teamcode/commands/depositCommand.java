package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.opmodes.ShooterCalculator;
import org.firstinspires.ftc.teamcode.subsystems.depositMechanism;

public class depositCommand {
    // commands for deposit mechanism
    depositMechanism deposit;
    ShooterCalculator shootCalc;
    HardwareMap hmap;
    Telemetry localTelemetry;

    public depositCommand(HardwareMap hardwareMap, Telemetry telemetry) {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;
        this.deposit = new depositMechanism(hardwareMap, telemetry);
        this.shootCalc = new ShooterCalculator(); // was missing, caused the NullPointerException
    }

    /** Starts the motor for shooting */
    public Command startDeposit(double power) {
        return Command.build()
                .setStart(() -> deposit.setDepositPower(power))
                .setExecute(() -> deposit.periodic())
                .setDone(() -> true)
                .requiring();
    }

    public Command setDepostPower(double power) {
        return Command.build()
                .setStart(() -> deposit.setDepositPower(power))
                .setDone(() -> true)
                .requiring();
    }

    /** Stop shooting command */
    public Command idleDeposit() {
        return Command.build()
                .setStart(() -> deposit.setDepositPower(-0.5))
                .setExecute(() -> deposit.periodic())
                .setDone(() -> true)
                .requiring();
    }

    public Command raiseSpeed() {
        return Command.build()
                .setStart(() -> deposit.raise())
                .setExecute(() -> deposit.periodic())
                .setDone(() -> true)
                .requiring();
    }

    public Command lowerSpeed() {
        return Command.build()
                .setStart(() -> deposit.lower())
                .setExecute(() -> deposit.periodic())
                .setDone(() -> true)
                .requiring();
    }

    //public double turnVal(double x, double y) {
      //  ShooterCalculator.HiveTarget hive = 4
       // /ShooterCalculator.getTargetCoordinates();
//        return shootCalc.shootAngle(x, y);
//    }

    public void periodic() {
        deposit.periodic();
    }
}