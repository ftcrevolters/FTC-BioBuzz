package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.api.Paths.*;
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
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "Red1", group = "Autonomous")
public class Red1 extends LinearOpMode {

    private Follower follower;
    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59.5375, 9.1792, 90);
    private final Pose path1 = poseFactory.of(59.1444, 22.0465, 90);
    private final Pose point2Start = poseFactory.of(59.1444, 22.0465, 90);
    private final Pose point2 = poseFactory.of(6.6667, 8.833, 270);
    private final Pose point2Control1 = poseFactory.of(22.9306, 22.9078, 0);
    private final Pose point3Start = poseFactory.of(6.6667, 8.833, 270);
    private final Pose point3 = poseFactory.of(59.0275, 19.5147, 90);
    private final Pose point3Control1 = poseFactory.of(22.7589, 32.6547, 0);
    private final Pose point4Start = poseFactory.of(59.0275, 19.5147, 90);
    private final Pose point4 = poseFactory.of(8.4495, 45.7553, 180);
    private final Pose point5Start = poseFactory.of(8.4495, 45.7553, 180);
    private final Pose point5 = poseFactory.of(58.4681, 118.0537, 270);
    private final Pose point5Control1 = poseFactory.of(23.2184, 118.0356, 0);
    private final Pose point6Start = poseFactory.of(58.4681, 118.0537, 270);
    private final Pose point6 = poseFactory.of(46.9873, 132.416, 90);
    private final Pose point7Start = poseFactory.of(46.9873, 132.416, 90);
    private final Pose point7 = poseFactory.of(5.8786, 112.8032, 180);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                robot.transferCommand.block(),
                robot.intakeCommand.startIntake(),
                robot.depositCommand.startDeposit(),
                robot.Follow(path1()),
                robot.transferCommand.unblock(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.Follow(path2()),
                robot.Follow(path3()),
                robot.transferCommand.unblock(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.Follow(path4()),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(path5()),
                robot.transferCommand.unblock(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.Follow(path6()),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(path7())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.curve(point5Start, point5Control1, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    public Path path7() {
        return Paths.line(point7Start, point7).linear(point7Start, point7);
    }
}

