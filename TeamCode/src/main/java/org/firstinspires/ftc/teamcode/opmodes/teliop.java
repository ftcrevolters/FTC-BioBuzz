package org.firstinspires.ftc.teamcode.opmodes;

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

    private boolean wasShooting = false;

    @Override
    public void init() {
        robot = new Robot(hardwareMap, telemetry);
        if (PoseStorage.isValid()) {
            robot.follower.setPose(PoseStorage.currentPose);
            telemetry.addLine("Autonomous pose restored");
        } else {
            robot.follower.setPose(new Pose(0, 0, 0));
            telemetry.addLine("WARNING: No saved pose");
        }
        Scheduler.reset();
    }

    @Override
    public void start() {
        robot.depositCommand.startDeposit(depositVelocity).schedule();
    }

    @Override
    public void loop() {
        Scheduler.execute();

        // Shoot
        if (gamepad1.right_trigger > 0.1) {
            robot.depositCommand.startDeposit(1500).schedule();
        }
        if (gamepad1.left_trigger > 0.1) {
            robot.depositCommand.startDeposit(0).schedule();
        }

        // Transfer and intake
        if (gamepad1.a) {
            robot.transferCommand.startTransfer().schedule();
            robot.intakeCommand.startIntake(0.7).schedule();
        }
        if (gamepad1.b) {
            robot.transferCommand.stopTransfer().schedule();
            robot.intakeCommand.stopIntake().schedule();
        }
        if (gamepad1.x) {
            robot.transferCommand.reverseTransfer().schedule();
            robot.intakeCommand.spitIntake().schedule();
        }

        // Gate
        if (gamepad1.right_bumper) {
            robot.transferCommand.unblock().schedule();
        }
        if (gamepad1.left_bumper) {
            robot.transferCommand.block().schedule();
        }

        // flower
        if (gamepad1.dpad_down) {
            robot.intakeCommand.TakeFlower().schedule();
        }
        if (gamepad1.dpad_up) {
            robot.intakeCommand.RaiseFlower().schedule();
        }

        Pose current = robot.follower.pose();

        if (gamepad1.y) {
            hiveY = current.y() > 72 ? 84 : 60;

            double dx = hiveX - current.x();
            double dy = hiveY - current.y();
            double heading = Math.atan2(dy, dx);
            double dist = Math.hypot(dx, dy);

            // How map function Works
            //• Normalize: Subtract range_min from distance and divide by the range span
            //              (range_max - range_min) to find where distance sits.
            //• Scale:     Multiply that by the target span motor_max - motor_min.
            //• Offset:    Add motor_min to shift the result into the new starting bound.
            double t = Math.min(1, Math.max(0, (dist - 30.0) / (48.0 - 30.0)));
            double motorVelocity = 1450 + t * (1590 - 1450);

            robot.follower.hold(robot.poseFactory.of(current.x(), current.y(), heading));
            robot.depositCommand.startDeposit(motorVelocity).schedule();

            double err = Math.atan2(Math.sin(heading - current.heading()),
                    Math.cos(heading - current.heading()));
            if (Math.abs(err) < Math.toRadians(3)) {
                robot.transferCommand.startTransfer().schedule();
                robot.intakeCommand.startIntake(0.7).schedule();
            }

            wasShooting = true;
            telemetry.addData("Distance", dist);
            telemetry.addData("Velocity", motorVelocity);
            telemetry.addData("Aim error (deg)", Math.toDegrees(err));
        } else {
            if (wasShooting) {
                robot.transferCommand.stopTransfer().schedule();
                robot.intakeCommand.stopIntake().schedule();
                wasShooting = false;
            }
            robot.follower.manual(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);
        }

        telemetry.addData("Pose", "x=%.1f y=%.1f h=%.1f",
                current.x(), current.y(), Math.toDegrees(current.heading()));

        robot.follower.update();
        robot.update();
        telemetry.update();
    }
}