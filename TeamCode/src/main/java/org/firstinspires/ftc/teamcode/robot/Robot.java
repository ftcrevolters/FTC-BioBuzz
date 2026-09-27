package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Intake;

public class Robot {
    public HardwareMap Hmap;
    public Telemetry Tmet;
    public Intake intake;
    public Robot(OpMode opmode){
        Hmap=opmode.hardwareMap;
        Tmet=opmode.telemetry;
        intake = new Intake(this);
    }
}
