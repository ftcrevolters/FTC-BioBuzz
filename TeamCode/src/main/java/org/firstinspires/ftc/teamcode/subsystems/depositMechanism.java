package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;


public class depositMechanism{

    // Declare variables for the intake mechanism with all the hardware needed
    private DcMotorEx depositMotor, depositMotor2;
    private HardwareMap hmap;
    private Telemetry localTelemetry;
    private double depositVelocity;

    // Constructor for the intake mechanism

    public depositMechanism(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;

        depositMotor = hmap.get(DcMotorEx.class, "depositMotor");
        depositMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        depositMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        depositMotor.setDirection(DcMotor.Direction.FORWARD);

        depositMotor2 = hmap.get(DcMotorEx.class, "depositMotor2");
        depositMotor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        depositMotor2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        depositMotor2.setDirection(DcMotor.Direction.FORWARD);
    }

    public void setDepositVelocity(double velocity)
    {
        depositVelocity = velocity;
    }

    public void start(double velocity)
    {
        depositMotor.setVelocity(velocity);
        depositMotor2.setVelocity(velocity);
    }

    public double getVelocity()
    {
        return depositMotor.getVelocity();
    }
    public void periodic()
    {

    }
}
