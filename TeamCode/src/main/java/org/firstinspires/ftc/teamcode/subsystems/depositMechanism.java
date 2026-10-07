package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;


public class depositMechanism{

    // Declare variables for the intake mechanism with all the hardware needed
    private DcMotor depositMotor;
    private HardwareMap hmap;
    private Telemetry telemetry;

    private int DEPOSIT_STATUS;
    private double depositPower = 0.5;



    // Constructor for the intake mechanism

    public depositMechanism(HardwareMap hardwareMap, Telemetry telemetry) {
        this.hmap = hardwareMap;
        this.telemetry = telemetry;
        depositMotor = hmap.get(DcMotor.class, "depositMotor");
        depositMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);


        telemetry.addData("Deposit Mechanism", "Initialized");
        telemetry.update();
    }
    // Methods for the deposit mechanism

    // Getters for the deposit mechanism

    // Setters for the deposit mechanism

    // Update method for the deposit mechanism

    // periodic method for the deposit mechanism

    // commands for the deposit mechanism
    public Command startDeposit() {
        return Command.build()
                .setStart(() -> depositMotor.setPower(0.7))
                .setDone(() -> true)
                .requiring(depositMotor);
    }

    public Command startShoot() {
        return Command.build()
                .setStart(() -> {})
                .setDone(() -> false)
                .requiring(depositMotor)
                .setInterruptedBehavior(InterruptedBehavior.END)
                .setBlockedBehavior(BlockedBehavior.CANCEL)
                .setConflictBehavior(ConflictBehavior.OVERRIDE);
    }
    public Command endShoot() {
        return Command.build()
                .setStart(() -> {
                    depositMotor.setPower(0);
                })
                .setDone(() -> true)
                .requiring(depositMotor);
    }

    public void start()
    {
        depositMotor.setPower(depositPower);
    }

    public int getDeposit(){
        return DEPOSIT_STATUS;
    }

    public void setDeposit(double power)
    {
        depositPower = power;
    }

    private void update()
    {
        if (depositPower == 0)
            DEPOSIT_STATUS = 0;
        if (depositPower > 0)
            DEPOSIT_STATUS = 1;
        if (depositPower < 0)
            DEPOSIT_STATUS = -1;
    }

    public void periodic()
    {
        update();
    }

}
