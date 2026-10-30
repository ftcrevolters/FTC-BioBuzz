package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcontroller.external.samples.ConceptAprilTag;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.robot.Robot;
import org.firstinspires.ftc.teamcode.robot.Robot_Opmode;
@TeleOp
public class teliop extends OpMode {

    private HardwareMap hmap;
    private Telemetry telemetry;

    //private Follower follower;

    private Robot robot;
    @Override
    public void init() {
        hmap = hardwareMap;
        //follower = Constants.create(hmap);
        robot = new Robot(hmap);
    }

    @Override
    public void start(){
        //robot.intake.on().schedule();

    }
    @Override
    public void loop(){
        double power = gamepad1.right_trigger;

        if(gamepad1.right_trigger_pressed){
            //robot.intake.on().schedule();
            //robot.deposit.on().schedule();
            //robot.transfer.on().schedule
            //robot.startIntake(power);

        }
        if(power == 0){
            //robot.intake.off().schedule();
            //robot.deposit.off().schedule();
            //robot.transfer.off().scheduele();
            //robot.stopIntake();


        }

        double forward = -gamepad1.left_stick_y;
        double lateral = -gamepad1.left_stick_x;
        double turn = -gamepad1.right_stick_x;

        robot.drive(forward, lateral, turn);
        //follower.manual(forward, lateral, turn);

        robot.update();
        //follower.update();
        }
    }
