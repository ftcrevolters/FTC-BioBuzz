package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class transferMechanism {
    private DcMotor transferMotor;
    private int TRANSFER_STATUS;
    private double transferPower = 0.5;
    private HardwareMap hmap;
    private Telemetry telemetry;

    public transferMechanism(HardwareMap hardwareMap, Telemetry telemetry) {
        this.hmap = hardwareMap;
        this.telemetry = telemetry;
        transferMotor = hmap.get(DcMotor.class, "intakeMotor");
        transferMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        telemetry.addData("Intake Mechanism", "Initialized");
        telemetry.update();
    }

    /**
     * Starts the transfer command
     */

    public void start() {
        transferMotor.setPower(transferPower);
    }


    public int getDeposit() {
        return TRANSFER_STATUS;
    }

    public void setDeposit(double power) {
        transferPower = power;
    }

    /**
     * Checks status of transfer
     */

    private void update() {
        if (transferPower == 0)
            TRANSFER_STATUS = 0;
        if (transferPower > 0)
            TRANSFER_STATUS = 1;
        if (transferPower < 0)
            TRANSFER_STATUS = -1;
    }

    public void periodic() {
        update();
    }

    /**
     * Ends shoot command for transfer
     */
    public void endShoot() {
        transferMotor.setPower(0);
    }
}
