package org.firstinspires.ftc.teamcode.robot;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

public abstract class robotOpMode extends OpMode {
    protected Robot robot;
    public void init(){
        Scheduler.reset();
        robot = new Robot(this);
        schedule(
                robot.intake.periodic()
        );
    }
    @Override
    public void init_loop(){
        Scheduler.execute();
    }
    @Override
    public void loop(){
        Scheduler.execute();
        robot.Tmet.update();
    }
}
