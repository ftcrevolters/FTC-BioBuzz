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
    private DcMotorEx depositMotor, depositMotor2;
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
        depositMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        depositMotor.setDirection(DcMotor.Direction.FORWARD);

        depositMotor2 = hmap.get(DcMotorEx.class, "depositMotor2");
        depositMotor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        depositMotor2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        depositMotor2.setDirection(DcMotor.Direction.FORWARD);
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
        depositMotor.setVelocity(depositPower);
        depositMotor2.setVelocity(depositPower);
        localTelemetry.addData("Current velocity",
                "Motor-1=%f, Motor-2=%f",
                depositMotor.getVelocity(),
                depositMotor2.getVelocity());
    }

    public void periodic()
    {
        update();
    }

    public void start()
    {
        depositMotor.setPower(depositPower);
        depositMotor2.setPower(depositPower);
    }
}
