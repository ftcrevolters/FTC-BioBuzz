package org.firstinspires.ftc.teamcode.robot;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public abstract class Robot_Opmode extends OpMode {
    protected Robot robot;

    public  void init(){
        Scheduler.reset();
        //robot = new Robot(this);
        //schedule(robot.intake.periodic());
    }
    @Override
    public void init_loop()
    {
        Scheduler.execute();
    }

    public abstract void init(HardwareMap hardwareMap, Telemetry telemetry);

    @Override
    public void loop()
    {
        Scheduler.execute();
        telemetry.update();
    }
}

