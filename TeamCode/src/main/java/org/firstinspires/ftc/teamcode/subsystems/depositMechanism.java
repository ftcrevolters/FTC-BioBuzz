package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

import dev.nextftc.robot.Mechanism;

public class depositMechanism implements Mechanism {

    // Declare variables for the intake mechanism with all the hardware needed
    private DcMotor armMotor;
    private HardwareMap hmap;
    private Telemetry telemetry;

    private final DcMotorEx wheel;

    // Constructor for the intake mechanism

    public depositMechanism(HardwareMap hardwareMap, Telemetry telemetry) {
        this.hmap = hardwareMap;
        this.telemetry = telemetry;
        armMotor = hmap.get(DcMotor.class, "armMotor");
        armMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        telemetry.addData("Deposit Mechanism", "Initialized");
        telemetry.update();
        wheel = hardwareMap.get(DcMotorEx.class, "wheelMotor");
        wheel.setDirection(DcMotor.Direction.FORWARD);
    }
    // Methods for the deposit mechanism

    // Getters for the deposit mechanism

    // Setters for the deposit mechanism

    // Update method for the deposit mechanism

    // periodic method for the deposit mechanism

    // commands for the deposit mechanism
    public Command startDeposit() {
        return Command.build()
                .setStart(() -> wheel.setPower(0.5))
                .setDone(() -> true)
                .requiring(wheel);
    }

    public Command startShoot() {
        return Command.build()
                .setStart(() -> {})
                .setDone(() -> false)
                .requiring(wheel)
                .setInterruptedBehavior(InterruptedBehavior.END)
                .setBlockedBehavior(BlockedBehavior.CANCEL)
                .setConflictBehavior(ConflictBehavior.OVERRIDE);
    }
    public Command endShoot() {
        return Command.build()
                .setStart(() -> {
                    wheel.setPower(0);
                })
                .setDone(() -> true)
                .requiring(wheel);
    }



    Command myFirstCommand = Command.build()
            .setStart(() -> {
            })
            .setExecute(() -> {
            })
            .setDone(() -> {
                return true;
            })
            .setEnd(endCondition -> {
            })
            .requiring(/* requirements */)
            .setInterruptedBehavior(InterruptedBehavior.END)
            .setBlockedBehavior(BlockedBehavior.CANCEL)
            .setConflictBehavior(ConflictBehavior.OVERRIDE)
            .setPriority(1);
}
