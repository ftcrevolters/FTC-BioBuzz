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
@TeleOp (name="Test Teleop", group = "reVolter-Teleop")
public class teliop extends OpMode {
    //private Follower follower;



    private Robot robot;
    double power4deposit = 0.7;

    @Override
    public void init() {
        robot = new Robot(hardwareMap,telemetry);
        Scheduler.reset();
    }

    @Override
    public void start() {
        robot.follower.setPose(robot.start);
    }

    @Override
    public void loop() {
        Scheduler.execute();
        robot.depositCommand.startDeposit(power4deposit);

        telemetry.addData("Deposit power",power4deposit);
        telemetry.update();
        if(gamepad1.right_bumper){
            robot.transferCommand.unblock().schedule();
        }

        if(gamepad1.left_bumper){
            robot.transferCommand.block().schedule();
        }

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
        if(gamepad2.dpad_up){
            robot.depositCommand.raiseSpeed().schedule();
        }
        if(gamepad2.dpad_down){
            robot.depositCommand.lowerSpeed().schedule();
        }
        double hiveX = 84;
        double hiveY = 84;
        Pose current = robot.follower.pose();
        Pose target;
        if (gamepad1.a){
           double deltaAngle = Math.toDegrees(
                    Math.atan2((hiveY - current.y()),(hiveX - current.x()))
            );

             target = robot.poseFactory.of(current.x(), current.y(), deltaAngle);

            robot.follower.hold(target);
            robot.follower.update();
            telemetry.addData("Current position:", "x=%f, y=%f, h=%f",
                    target.x(), target.y(), target.heading());
            waitMs(4000);
        }

        {
            double distance = Math.sqrt(
                    (hiveY - current.y())*(hiveY - current.y())+
            (hiveX - current.x())*(hiveX - current.x()));

            double power = (distance-10)/30;
            // robot.depositCommand.startDeposit(power);

            telemetry.addData("Current position:", "x=%f, y=%f, " +
                            "distance=%f, power=%f",
                    current.x(), current.y(), distance, power);
        }

        // robot.follower.manual(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);
        telemetry.addData("Current position:", "x=%f, y=%f, h=%f",
                current.x(), current.y(), current.heading());
       telemetry.update();
        robot.update();
    }
}