package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class intakeMechanism{

    // Declare variables for the intake mechanism with all the hardware needed
    private DcMotor intakeMotor;
    private DcMotor transferMotor;
    private Servo flowerIntake;
    // Beam breaker
    private DigitalChannel beamBreaker;
    // Intake state
    private int INTAKE_STATUS;
    private double intakePower =0.7;
    private int count;
    private HardwareMap hmap;
    private Telemetry localTelemetry;

    // Constructor for the intake mechanism
    /**
     * Constructor
     * @param hardwareMap
     * @param telemetry
     */
    public intakeMechanism(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;
        intakeMotor = hmap.get(DcMotor.class, "intakeMotor");
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        intakeMotor.setDirection(DcMotor.Direction.REVERSE);
        transferMotor = hmap.get(DcMotor.class, "transferMotor");
        transferMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        transferMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        flowerIntake = hmap.get(Servo.class, "flowerIntake");
        flowerIntake.setDirection(Servo.Direction.FORWARD);

        //telemetry.addData("Intake Mechanism", "Initialized");
        //telemetry.update();
    }
    // Methods for the intake mechanism

    /**
     * Start motor
     */
    public void start()
    {
        intakeMotor.setPower(intakePower);
        transferMotor.setPower(intakePower);
    }

    public void end()
    {
        intakeMotor.setPower(0);
        transferMotor.setPower(0);
        intakePower = 0;
    }

    // Getters for the intake mechanism
    // 0 - stop, 1 - intake, -1 - spit

    /**
     * Get Intake
     * @return
     */
    public int getIntake()
    {
        return INTAKE_STATUS;
    }
    // Setters for the intake mechanism
    /**
     * Set intake
     * @return
     */

    public void setIntake(double power)
    {
        intakePower = power;
    }
    public void getFlower()
    {
        flowerIntake.setPosition(0.6);
        localTelemetry.addData("flower servo position", flowerIntake.getPosition());
        localTelemetry.update();
    }
    public void raiseFlower()
    {
        flowerIntake.setPosition(0.12);
        localTelemetry.addData("flower servo position", flowerIntake.getPosition());
        localTelemetry.update();
    }

    // Update method for the intake mechanism

    /**
     * update
     * @return
     */
    public void update()
    {
        if (intakePower == 0)
            INTAKE_STATUS = 0;
        if (intakePower > 0)
            INTAKE_STATUS = 1;
        if (intakePower < 0)
            INTAKE_STATUS = -1;

        intakeMotor.setPower(intakePower);
        transferMotor.setPower(intakePower);
//        localTelemetry.addData("Intake motor power", intakeMotor.getPower());
//        localTelemetry.addData("flower servo position", flowerIntake.getPosition());
//        localTelemetry.update();
    }
    // periodic method for the intake mechanism

    /**
     * Number of pollens
     * @return
     */
    public int pollenCount()
    {
        return count;
    }
    public void periodic()
    {
        update();
    }
}
