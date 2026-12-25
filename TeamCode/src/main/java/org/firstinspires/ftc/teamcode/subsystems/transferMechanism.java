package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class transferMechanism {
    private DcMotor transferMotor1;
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
        transferServo.setPosition(UNBLOCK);
        waitMs(1000);
        transferMotor1.setPower(TRANSFERPOWER);
    }


    public int getTransfer()
    {
        return TRANSFER_STATUS;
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

    /**
     * Ends shoot command for transfer
     */
    public void endShoot()
    {
        transferMotor1.setPower(0);
        transferServo.setPosition(BLOCK);
    }
    public void block()
    {
        transferServo.setPosition(BLOCK);
    }
    public void unblock()
    {
        transferServo.setPosition(UNBLOCK);
    }
}