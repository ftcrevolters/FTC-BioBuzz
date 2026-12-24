package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "Red1", group = "Autonomous")
public class RedNear extends LinearOpMode {

    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.29, 7.931, 90);
    private final Pose path1 = poseFactory.of(58.5071, 23.1075, 90);
    private final Pose point2Start = poseFactory.of(58.5071, 23.1075, 90);
    private final Pose point2 = poseFactory.of(9.3457, 46.6467, 180);
    private final Pose point3Start = poseFactory.of(9.3457, 46.6467, 180);
    private final Pose point3 = poseFactory.of(58.1839, 23.2318, 90);
    private final Pose point4Start = poseFactory.of(58.1839, 23.2318, 90);
    private final Pose point4 = poseFactory.of(46.8772, 131.5382, 90);
    private final Pose point4Control1 = poseFactory.of(69.2759, 101.3972, 0);
    private final Pose point5Start = poseFactory.of(46.8772, 131.5382, 90);
    private final Pose point5 = poseFactory.of(57.9569, 119.3845, 270);
    private final Pose point6Start = poseFactory.of(57.9569, 119.3845, 270);
    private final Pose point6 = poseFactory.of(11.448, 120.177, 180);

    public Path goToShoot() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path goToFlower() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path FlowerToShoot() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path goToOtherFlower() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    public Path Shoot() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path Base() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                robot.depositCommand.startDeposit(1440),
                robot.transferCommand.block(),
                robot.transferCommand.unblock(),
                robot.Follow(goToShoot()),
                robot.intakeCommand.startIntake(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(goToFlower()),
                waitMs(2000),
                robot.Follow(FlowerToShoot()),
                robot.transferCommand.unblock(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.Follow(goToOtherFlower()),
                waitMs(2000),
                robot.Follow(Shoot()),
                robot.transferCommand.unblock(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.Follow(Base())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();

        robot.setPose(start);
        robot.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            robot.follower.update();
            Scheduler.execute();

            telemetry.addData("x", robot.follower.pose().x());
            telemetry.addData("y", robot.follower.pose().y());
            telemetry.addData("heading", robot.follower.pose().heading());

            if (robot.follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", robot.follower.distanceToEndpoint());
                telemetry.addData("Path number", robot.follower.pathIndex());
            }

            telemetry.update();
        }
    }


}

