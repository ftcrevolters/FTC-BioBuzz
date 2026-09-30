package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

import dev.nextftc.robot.Mechanism;

public class intakeMechanism implements Mechanism {

    // Declare variables for the intake mechanism with all the hardware needed
    private DcMotor armMotor;

    private DcMotor intakeMotor;

    private HardwareMap hmap;
    private Telemetry telemetry;

    // Constructor for the intake mechanism

    public intakeMechanism(HardwareMap hardwareMap, Telemetry telemetry) {
        this.hmap = hardwareMap;
        this.telemetry = telemetry;
        armMotor = hmap.get(DcMotor.class, "armMotor");
        armMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intakeMotor = hmap.get(DcMotor.class, "intakeMotor");
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        telemetry.addData("Intake Mechanism", "Initialized");
        telemetry.update();
    }
    // Methods for the intake mechanism

    // Getters for the intake mechanism

    // Setters for the intake mechanism

    // Update method for the intake mechanism

    // periodic method for the intake mechanism

    // commands for the intake mechanism
    public Command raiseArm(double target) {
        return Command.build()
                //.setStart(() -> pid.setTarget(target))
                //.setExecute(() -> armMotor.setPower(pid.calculate(armMotor.getCurrentPosition())))
                .setDone(() -> Math.abs(target - armMotor.getCurrentPosition()) < 10)
                .setEnd(endCondition -> armMotor.setPower(0))
                .requiring(armMotor);
    }
    public Command startIntake(){
        return Command.build()
        .setStart(() -> intakeMotor.setPower(1))
                .requiring(intakeMotor);
    }
    public Command stopIntake(){
        return Command.build()
        .setStart(() -> intakeMotor.setPower(0))
                .requiring(intakeMotor);

    }

    public Command spitIntake(){
        return Command.build()
                .setStart(() -> intakeMotor.setPower(-1))
                .requiring(intakeMotor);
    }

    Command myFirstCommand = Command.build()
            .setStart(() -> { })
            .setExecute(() -> {  })
            .setDone(() -> {return true;})
            .setEnd(endCondition -> {})
            .requiring(/* requirements */)
            .setInterruptedBehavior(InterruptedBehavior.END)
            .setBlockedBehavior(BlockedBehavior.CANCEL)
            .setConflictBehavior(ConflictBehavior.OVERRIDE)
            .setPriority(1);
}
