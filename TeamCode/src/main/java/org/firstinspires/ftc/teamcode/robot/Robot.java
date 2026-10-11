package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.commands.depositCommand;
import org.firstinspires.ftc.teamcode.commands.transferCommand;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.intakeMechanism;
import org.firstinspires.ftc.teamcode.commands.intakeCommand;

public class Robot {
    public HardwareMap hardwaremap;
    public Telemetry telemetry;
    intakeCommand intakeCommand;
    depositCommand depositCommand;
    transferCommand transferCommand;

    public  Robot(OpMode opmode){
        hardwaremap = opmode.hardwareMap;
        telemetry = opmode.telemetry;
        this.intakeCommand = new intakeCommand(hardwaremap, telemetry);
        this.depositCommand = new depositCommand(hardwaremap, telemetry);
        this.transferCommand = new transferCommand(hardwaremap, telemetry);
    }


}
