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

    public Path shoot() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path shootToFlower() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path backToShoot() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path otherFlower() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    public Path otherShoot() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path base() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                robot.transferCommand.block(),
                robot.depositCommand.startDeposit(0.7),
                robot.Follow(shoot()),
                robot.transferCommand.unblock(),
                waitMs(1000),
                robot.intakeCommand.startIntake(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(shootToFlower()),
                waitMs(2000),
                robot.intakeCommand.stopIntake(),
                robot.Follow(backToShoot()),
                robot.transferCommand.unblock(),
                waitMs(1000),
                robot.intakeCommand.startIntake(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.Follow(otherFlower()),
                waitMs(2000),
                robot.intakeCommand.stopIntake(),
                robot.Follow(otherShoot()),
                robot.transferCommand.unblock(),
                waitMs(1000),
                robot.intakeCommand.startIntake(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.Follow(base()));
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

