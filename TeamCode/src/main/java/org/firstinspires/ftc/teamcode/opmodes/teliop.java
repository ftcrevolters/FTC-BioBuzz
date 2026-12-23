package org.firstinspires.ftc.teamcode.opmodes;
import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.robot.Robot;
import com.qualcomm.robotcore.hardware.VoltageSensor;

@TeleOp (name="Test Teleop", group = "reVolter-Teleop")
public class teliop extends OpMode {
    //private Follower follower;

    private Robot robot;
    private VoltageSensor batteryVoltage;
    double power4deposit = 0.7;

    double hiveX = 84;
    double hiveY = 84;
    Pose target;

    @Override
    public void init() {
        robot = new Robot(hardwareMap,telemetry);
        batteryVoltage = hardwareMap.get(VoltageSensor.class,"Control Hub");
        Scheduler.reset();
    }

    @Override
    public void start() {
        robot.follower.setPose(robot.start);
        robot.depositCommand.startDeposit(power4deposit).schedule();
    }

    @Override
    public void loop() {
        Scheduler.execute();
//        if(gamepad1.right_bumper){
//            robot.transferCommand.unblock().schedule();
//        }
//
//        if(gamepad1.left_bumper){
//            robot.transferCommand.block().schedule();
//        }

        if (gamepad1.right_trigger > 0.1) {
            robot.intakeCommand.startIntake().schedule();
        } else if (gamepad1.left_trigger > 0.1) {
            robot.intakeCommand.spitIntake().schedule();
        }
        else{
            robot.intakeCommand.stopIntake().schedule();
        }

        if (gamepad1.dpad_down){
            robot.intakeCommand.TakeFlower().schedule();
        }
        if(gamepad1.dpad_up){
            robot.intakeCommand.RaiseFlower().schedule();
        }



        Pose current = robot.follower.pose();
        double deltaAngle = Math.toDegrees(
                Math.atan2((hiveY - current.y()),(hiveX - current.x()))
        );
        if (gamepad1.b)
        {
            hiveY=60;
        }
        if (gamepad1.y)
        {
            hiveY=84;
        }

        if (gamepad1.a){
//            double deltaAngle = Math.toDegrees(
//                    Math.atan2((hiveY - current.y()),(hiveX - current.x()))
//            );

            target = robot.poseFactory.of(current.x(), current.y(), deltaAngle);

            robot.follower.hold(target);
            robot.follower.update();
            telemetry.addData("Current position:", "x=%f, y=%f, h=%f",
                    target.x(), target.y(), target.heading());
            waitMs(4000);
            if(current.heading() == deltaAngle && current.y() > 30 + hiveY && hiveY == 84){
                robot.transferCommand.unblock().schedule();
                waitMs(500);
                robot.intakeCommand.startIntake().schedule();

            }
            else if(current.heading() == deltaAngle && current.y() < hiveY - 30 && hiveY == 60){
                robot.transferCommand.unblock().schedule();
                waitMs(500);
                robot.intakeCommand.startIntake().schedule();

            }else{robot.transferCommand.block();}


        }

        {
            double range_min = 30.0;
            double range_max = 48.0;
            double motor_min = 1450;
            double motor_max = 1590;

            double robotDistance = Math.sqrt(
                    (hiveY - current.y())*(hiveY - current.y())+
            (hiveX - current.x())*(hiveX - current.x()));

            // How map function Works
            //• Normalize: Subtract range_min from distance and divide by the range span
            //              (range_max - range_min) to find where distance sits.
            //• Scale:     Multiply that by the target span motor_max - motor_min.
            //• Offset:    Add motor_min to shift the result into the new starting bound.

            double normalize = (robotDistance-range_min)/(range_max-range_min);
            double scale =  normalize*(motor_max-motor_min);
            double motorVelocity = motor_min + scale;

            // double batterOffset = 13/ batteryVoltage.getVoltage();

            robot.depositCommand.startDeposit(motorVelocity).schedule();

            telemetry.addData("Current position:",
                    "x=%f, y=%f, distance=%f, velocity=%f, HiveX=%f HiveY=%f",
                    current.x(), current.y(), robotDistance, motorVelocity, hiveX, hiveY);
        }


        robot.follower.manual(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);
        telemetry.update();
        robot.update();
    }
}