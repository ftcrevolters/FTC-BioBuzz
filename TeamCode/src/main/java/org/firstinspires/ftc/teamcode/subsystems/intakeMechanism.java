package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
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
    final private double RAISE = 1.0;
    final private double LOWER = 0.55;
    private double intakePower =0.3;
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
        flowerIntake = hmap.get(Servo.class, "flowerIntake");
        flowerIntake.setDirection(Servo.Direction.FORWARD);
    }
    // Methods for the intake mechanism

    /**
     * Start motor
     */
    public void start()
    {
        intakeMotor.setPower(intakePower);
    }

    public void end()
    {
        intakeMotor.setPower(0);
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
    public void lowerFlower()
    {
        flowerIntake.setPosition(LOWER);
        localTelemetry.addData("flower servo position", flowerIntake.getPosition());
        localTelemetry.update();
    }
    public void raiseFlower()
    {
        flowerIntake.setPosition(RAISE);
        localTelemetry.addData("flower servo position", flowerIntake.getPosition());
        localTelemetry.update();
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
        if (intakePower == 0)
            INTAKE_STATUS = 0;
        if (intakePower > 0)
            INTAKE_STATUS = 1;
        if (intakePower < 0)
            INTAKE_STATUS = -1;
    }
}
