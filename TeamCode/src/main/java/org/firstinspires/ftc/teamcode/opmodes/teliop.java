package org.firstinspires.ftc.teamcode.opmodes;
import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.Robot;

@TeleOp (name="Test Teleop", group = "reVolter-Teleop")
public class teliop extends OpMode {
    //private Follower follower;

    private Robot robot;
    double depositVelocity = 1590;

    double hiveX = 84;
    double hiveY = 84;
    Pose target;

    @Override
    public void init() {
        robot = new Robot(hardwareMap,telemetry);
        if (PoseStorage.isValid()) {

            robot.follower.setPose(
                    PoseStorage.currentPose
            );

            telemetry.addLine("Autonomous pose restored");

        } else {

            robot.follower.setPose(
                    new Pose(0, 0, 0)
            );

            telemetry.addLine("WARNING: No saved pose");
        }
        Scheduler.reset();
    }

    @Override
    public void start() {
        robot.follower.setPose(robot.start);
        robot.depositCommand.startDeposit(depositVelocity).schedule();
    }

    @Override
    public void loop() {
        Scheduler.execute();

       // Shoot
        if (gamepad1.right_trigger > 0.1) {
            robot.depositCommand.startDeposit(1500);
        }
        if (gamepad1.left_trigger > 0.1) {
            robot.depositCommand.startDeposit(0);
        }

        // Transfer and intake
        if(gamepad1.a)
        {
            robot.transferCommand.startTransfer().schedule();
            robot.intakeCommand.startIntake(0.7).schedule();
        }
        if(gamepad1.b)
        {
            robot.transferCommand.stopTransfer().schedule();
            robot.intakeCommand.stopIntake().schedule();
        }
        if(gamepad1.x)
        {
            robot.transferCommand.reverseTransfer().schedule();
            robot.intakeCommand.spitIntake().schedule();
        }

        // Gate
        if(gamepad1.right_bumper){
            robot.transferCommand.unblock().schedule();
        }
        if(gamepad1.left_bumper){
            robot.transferCommand.block().schedule();
        }

        // flower
        if (gamepad1.dpad_down){
            robot.intakeCommand.TakeFlower().schedule();
        }
        if(gamepad1.dpad_up){
            robot.intakeCommand.RaiseFlower().schedule();
        }

        Pose current = robot.follower.pose();
        double deltaAngle;
        double robotDistance;

        if (gamepad1.y)
        {
            if (current.y() > 72)
            {
                hiveY = 84;
            }else{
                hiveY = 60;
            }
            deltaAngle = Math.toDegrees(
                    Math.atan2((hiveY - current.y()),(hiveX - current.x())));
            robotDistance = Math.sqrt(
                    (hiveY - current.y())*(hiveY - current.y())+
                            (hiveX - current.x())*(hiveX - current.x()));

            double range_min = 30.0;
            double range_max = 48.0;
            double motor_min = 1450;
            double motor_max = 1590;
            // How map function Works
            //• Normalize: Subtract range_min from distance and divide by the range span
            //              (range_max - range_min) to find where distance sits.
            //• Scale:     Multiply that by the target span motor_max - motor_min.
            //• Offset:    Add motor_min to shift the result into the new starting bound.
            double normalize = (robotDistance-range_min)/(range_max-range_min);
            double scale =  normalize*(motor_max-motor_min);
            double motorVelocity = motor_min + scale;

            target = robot.poseFactory.of(current.x(), current.y(), deltaAngle);

            robot.follower.hold(target);
            robot.follower.update();
            waitMs(4000);
            robot.intakeCommand.startIntake(gamepad1.right_trigger).schedule();
            robot.depositCommand.startDeposit(motorVelocity).schedule();

            telemetry.addData("Current position:",
                    "x=%f, y=%f, distance=%f, velocity=%f, HiveX=%f HiveY=%f",
                    current.x(), current.y(), robotDistance, motorVelocity, hiveX, hiveY);
        }

        robot.follower.manual(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);
        robot.follower.update();
        telemetry.update();
        robot.update();
    }
}