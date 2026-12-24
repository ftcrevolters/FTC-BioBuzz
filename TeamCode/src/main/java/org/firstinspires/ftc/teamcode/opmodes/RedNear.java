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

@Autonomous(name = "RedNear", group = "Autonomous")
public class RedNear extends LinearOpMode {

    private Follower follower;
    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59.5375, 9.1792, 90);
    private final Pose point1 = poseFactory.of(8.4495, 45.7553, 180);
    private final Pose point2Start = poseFactory.of(8.4495, 45.7553, 180);
    private final Pose point2 = poseFactory.of(58.4681, 118.0537, 270);
    private final Pose point2Control1 = poseFactory.of(23.2184, 118.0356, 0);
    private final Pose point3Start = poseFactory.of(58.4681, 118.0537, 270);
    private final Pose point3 = poseFactory.of(46.9873, 132.416, 90);
    private final Pose point4Start = poseFactory.of(46.9873, 132.416, 90);
    private final Pose point4 = poseFactory.of(58.9411, 112.2136, 270);
    private final Pose point5Start = poseFactory.of(58.9411, 112.2136, 270);
    private final Pose point5 = poseFactory.of(8.4768, 115.6425, 180);

    public Command autoRoutine() {
        return sequential(
                robot.Follow(path1()),
                robot.Follow(path2()),
                robot.Follow(path3()),
                robot.Follow(path4()),
                robot.Follow(path5())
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
        return Paths.line(start, point1).linear(start, point1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }
}


