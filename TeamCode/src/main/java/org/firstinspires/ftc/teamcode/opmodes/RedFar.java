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

@Autonomous(name = "RedFar", group = "Autonomous")
public class RedFar extends LinearOpMode {
    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59.9306, 133.1882, 270);
    private final Pose point1 = poseFactory.of(58.1984, 11.0897, 90);
    private final Pose point1Control1 = poseFactory.of(70.4627, 70.4354, 0);
    private final Pose point2Start = poseFactory.of(58.1984, 11.0897, 90);
    private final Pose point2 = poseFactory.of(12.3225, 46.2732, 180);
    private final Pose point3Start = poseFactory.of(12.3225, 46.2732, 180);
    private final Pose point3 = poseFactory.of(58.8526, 118.2698, 270);
    private final Pose point3Control1 = poseFactory.of(22.9749, 118.5878, 0);
    private final Pose point4Start = poseFactory.of(58.8526, 118.2698, 270);
    private final Pose point4 = poseFactory.of(47.2151, 130.4813, 90);
    private final Pose point5Start = poseFactory.of(47.2151, 130.4813, 90);
    private final Pose point5 = poseFactory.of(58.579, 114.3521, 270);
    private final Pose point6Start = poseFactory.of(58.579, 114.3521, 270);
    private final Pose point6 = poseFactory.of(9.2099, 113.269, 180);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                robot.transferCommand.block(),
                robot.depositCommand.startDeposit(0.7),
                robot.Follow(path1()),
                robot.transferCommand.unblock(),
                waitMs(3000),
                robot.transferCommand.block(),
                robot.Follow(path2()),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(path3()),
                robot.transferCommand.unblock(),
                waitMs(3000),
                robot.transferCommand.block(),
                robot.Follow(path4()),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(path5()),
                robot.transferCommand.unblock(),
                waitMs(3000),
                robot.transferCommand.block(),
                robot.Follow(path6())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        robot.follower = Constants.create(hardwareMap);
        robot.follower.setPose(start);
        robot.follower.update();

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

    public Path path1() {
        return Paths.curve(start, point1Control1, point1).linear(start, point1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }
}

