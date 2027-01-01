package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class transferMechanism {
    private DcMotor transferMotor;
    private int TRANSFER_STATUS;
    private final double TRANSFERPOWER = 0.75;

    private final double UNBLOCK = 0.5;
    private final double BLOCK = 1.0;
    public Servo transferServo;
    private HardwareMap hmap;
    private Telemetry localTelemetry;

    public transferMechanism(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;
        transferMotor = hmap.get(DcMotor.class, "transferMotor");
        transferMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        transferMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        transferServo = hmap.get(Servo.class, "transferServo");

        telemetry.addData("Transfer Mechanism", "Initialized");
        telemetry.update();
    }

    public void startTransfer()
    {
        transferMotor.setPower(TRANSFERPOWER);
    }
    public void reverseTransfer()
    {
        transferMotor.setPower(-TRANSFERPOWER);
    }

    public void stopTransfer()
    {
        transferMotor.setPower(0);
    }
    public void block()
    {
        transferServo.setPosition(BLOCK);
    }
    public void unblock()
    {
        transferServo.setPosition(UNBLOCK);
    }

    public void periodic()
    {
        if (TRANSFERPOWER == 0)
            TRANSFER_STATUS = 0;
        if (TRANSFERPOWER > 0)
            TRANSFER_STATUS = 1;
        if (TRANSFERPOWER < 0)
            TRANSFER_STATUS = -1;
    }

}