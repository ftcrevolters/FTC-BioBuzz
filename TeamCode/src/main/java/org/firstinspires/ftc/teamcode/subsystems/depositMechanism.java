package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;


public class depositMechanism{

    // Declare variables for the intake mechanism with all the hardware needed
    private DcMotor depositMotor;
    private DcMotor depositMotor2;
    private HardwareMap hmap;
    private Telemetry localTelemetry;

    private ElapsedTime timer = new ElapsedTime();
    private int DEPOSIT_STATUS;

    double Kp = 0.0001;
    double Ki = 0.00001;
    double Kd = 0.000001;
    double Kf = 0.0005;
    private double depositPower = 0.6;

    double previousError = 0;
    double integral = 0;
    double targetVelocity = 1650;


    // Constructor for the intake mechanism

    public depositMechanism(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;
        depositMotor = hmap.get(DcMotor.class, "depositMotor");
        depositMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        depositMotor.setDirection(DcMotor.Direction.FORWARD);
        depositMotor2 = hmap.get(DcMotor.class, "depositMotor2");
        depositMotor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        depositMotor2.setDirection(DcMotor.Direction.FORWARD);
        telemetry.addData("Deposit Mechanism", "Initialized");
        telemetry.update();
    }

    /**
     * Starts the deposit command
     */
    public int getDeposit()
    {
        return DEPOSIT_STATUS;
    }

    /**
     * Starts the deposit power
     * @param power
     */
    public void setDeposit(double power)
    {
        depositPower = power;
    }

    /**
     * Checking Status for Deposit
     */
    double dt = 0;
    int lastPosition=0;
    int currentPosition = 0;
    double actualVelocity = 0;
    double error = 0;
    double derivative = 0;
    double pidOutput = 0;
    private void update()
    {
        if (depositPower == 0)
            DEPOSIT_STATUS = 0;
        if (depositPower > 0)
            DEPOSIT_STATUS = 1;
        if (depositPower < 0)
            DEPOSIT_STATUS = -1;

        dt = timer.seconds();
        timer.reset();
        lastPosition = depositMotor.getCurrentPosition();
        currentPosition = depositMotor.getCurrentPosition();
        // 1. Calculate actual velocity in ticks per second
        actualVelocity = (currentPosition - lastPosition) / (dt > 0 ? dt : 0.001);
        lastPosition = currentPosition;
        error = targetVelocity - actualVelocity;
        integral += error * dt;
        derivative = (dt > 0) ? (error - previousError) / dt : 0;
        previousError = error;

        // Compute motor power output (-1.0 to 1.0)
        pidOutput = (Kp * error) + (Ki * integral) + (Kd * derivative) + (Kf * targetVelocity);

        // Clamp power between -1.0 and 1.0
        pidOutput = Math.max(-1.0, Math.min(1.0, pidOutput));

        if(depositPower == 0){
            pidOutput = 0;
        }
        depositMotor.setPower(pidOutput);
        depositMotor.setPower(depositPower);
        depositMotor2.setPower(depositPower);
        //localTelemetry.addData("deposit motor power", depositMotor.getPower());
        //localTelemetry.update();
    }

    public void periodic()
    {
        update();
    }

    public void start(){
        depositMotor.setPower(depositPower);
    }
    public void lower() {
        targetVelocity = targetVelocity - 50;
    }
    public void raise() {
        targetVelocity = targetVelocity + 50;
    }

}
