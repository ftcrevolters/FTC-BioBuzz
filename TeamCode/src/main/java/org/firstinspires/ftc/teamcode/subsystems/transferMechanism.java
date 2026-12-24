package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class transferMechanism {
    private DcMotor transferMotor1;
    private int TRANSFER_STATUS;
    private double transferPower = 0.75;
    public Servo transferServo;
    private HardwareMap hmap;
    private Telemetry localTelemetry;

    public transferMechanism(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;
        transferMotor1 = hmap.get(DcMotor.class, "transferMotor");
        transferMotor1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        transferMotor1.setDirection(DcMotorSimple.Direction.REVERSE);
        transferServo = hmap.get(Servo.class, "transferServo");

        telemetry.addData("Transfer Mechanism", "Initialized");
        telemetry.update();
    }

    /**
     * Starts the transfer command
     */
    public void start()
    {
        transferMotor1.setPower(-transferPower);
        transferServo.setPosition(1);
    }


    public int getTransfer()
    {
        return TRANSFER_STATUS;
    }

    /**
     * Checks status of transfer
     */
    private void update()
    {
        if (transferPower == 0)
            TRANSFER_STATUS = 0;
        if (transferPower > 0)
            TRANSFER_STATUS = 1;
        if (transferPower < 0)
            TRANSFER_STATUS = -1;
    }

    public void periodic()
    {
        update();
    }

    /**
     * Ends shoot command for transfer
     */
    public void endShoot() {
        transferMotor1.setPower(0);
        transferServo.setPosition(1);
    }
    public void block()
    {
        transferServo.setPosition(0.5);
    }
    public void unblock()
    {
        transferServo.setPosition(1);
    }
}