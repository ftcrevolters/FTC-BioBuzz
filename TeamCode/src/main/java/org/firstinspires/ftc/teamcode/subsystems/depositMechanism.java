package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;


public class depositMechanism{

    // Declare variables for the intake mechanism with all the hardware needed
    private DcMotorEx depositMotor;
    private DcMotorEx depositMotor2;
    private HardwareMap hmap;
    private Telemetry localTelemetry;
    private double depositPower;
    double targetVelocity = 1650;


    // Constructor for the intake mechanism

    public depositMechanism(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;

        depositMotor = hmap.get(DcMotorEx.class, "depositMotor");
        depositMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        depositMotor.setDirection(DcMotor.Direction.FORWARD);

        depositMotor2 = hmap.get(DcMotorEx.class, "depositMotor2");
        depositMotor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        depositMotor2.setDirection(DcMotor.Direction.FORWARD);

        telemetry.addData("Deposit Mechanism", "Initialized");
        telemetry.update();
    }

    /**
     * Starts the deposit power
     * @param power
     */
    public void setDepositPower(double power)
    {
        depositPower = power;
    }

    /**
     * Checking Status for Deposit
     */
    private void update()
    {
        depositMotor.setPower(depositPower);
        depositMotor2.setPower(depositPower);
    }

    public void periodic()
    {
        update();
    }

    public void start()
    {
        depositMotor.setPower(depositPower);
    }
    public void lower()
    {
        targetVelocity = targetVelocity - 50;
    }
    public void raise()
    {
        targetVelocity = targetVelocity + 50;
    }

}
