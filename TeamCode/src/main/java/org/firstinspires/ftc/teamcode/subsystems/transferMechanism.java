package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class transferMechanism {
    private DcMotor transferMotor1;
    private DcMotor transferMotor2;
    private int TRANSFER_STATUS;
    private double transferPower = 0.5;
    private HardwareMap hmap;
    private Telemetry localTelemetry;

    public transferMechanism(HardwareMap hardwareMap, Telemetry telemetry) {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;
        transferMotor1 = hmap.get(DcMotor.class, "transferMotor1");
        transferMotor1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        transferMotor2 = hmap.get(DcMotor.class, "transferMotor2");
        transferMotor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        telemetry.addData("Transfer Mechanism", "Initialized");
        telemetry.update();
    }

    /**
     * Starts the transfer command
     */

    public void start() {
        transferMotor1.setPower(transferPower);
        transferMotor2.setPower(-(transferPower));
    }


    public int getTransfer() {
        return TRANSFER_STATUS;
    }

    public void setTransfer(double power) {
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
        transferMotor1.setPower(0);
        transferMotor2.setPower(0);
    }
}