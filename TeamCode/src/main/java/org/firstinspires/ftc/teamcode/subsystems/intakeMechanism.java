package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class intakeMechanism{

    // Declare variables for the intake mechanism with all the hardware needed
    private DcMotor intakeMotor;
    // Beam breaker
    private DigitalChannel beamBreaker;

    // Intake state
    private int INTAKE_STATUS;
    private double intakePower =0.5;

    private int count;

    private HardwareMap hmap;
    private Telemetry localTelemetry;

    // Constructor for the intake mechanism

    /**
     * Constructor
     * @param hardwareMap
     * @param telemetry
     */

    public intakeMechanism(HardwareMap hardwareMap, Telemetry telemetry) {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;
        intakeMotor = hmap.get(DcMotor.class, "intakeMotor");
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        beamBreaker = hmap.get(DigitalChannel.class, "beamBreaker");

        telemetry.addData("Intake Mechanism", "Initialized");
        telemetry.update();
    }
    // Methods for the intake mechanism

    /**
     * Start motor
     */
    public void start()
    {
        intakeMotor.setPower(intakePower);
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
    public void periodic() { update(); }
}
