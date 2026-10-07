package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class transferMechanism {
    private DcMotor transferMotor;
    private double transferPower =0.5;
    private HardwareMap hmap;
    private Telemetry telemetry;
    public transferMechanism(HardwareMap hardwareMap, Telemetry telemetry){
        this.hmap = hardwareMap;
        this.telemetry = telemetry;
        transferMotor = hmap.get(DcMotor.class, "intakeMotor");
        transferMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        telemetry.addData("Intake Mechanism", "Initialized");
        telemetry.update();
    }
    
}
