package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.intakeMechanism;
import org.firstinspires.ftc.teamcode.commands.intakeCommand;

public class Robot {
    public HardwareMap hardwaremap;
    public Telemetry telemetry;
    public Intake intake;
    public  Robot(OpMode opmode){
        hardwaremap = opmode.hardwareMap;
        telemetry = opmode.telemetry;
        intakeMechanism intake = new intakeMechanism(hardwaremap, telemetry);
        intakeCommand intakeCommand = new intakeCommand(intake);
    }
}
