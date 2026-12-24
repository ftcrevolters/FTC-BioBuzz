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

@Autonomous(name = "blueNear2", group = "Autonomous")
public class blueNear2 extends LinearOpMode {

    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(80.45, 9.5811, 90);
    private final Pose path1 = poseFactory.of(82.718, 120.0304, 270);
    private final Pose path1Control1 = poseFactory.of(62.4008, 31.7809, 0);
    private final Pose point2Start = poseFactory.of(82.718, 120.0304, 270);
    private final Pose point2 = poseFactory.of(132.4682, 94.9774, 0);
    private final Pose point2Control1 = poseFactory.of(108.1972, 120.6961, 0);
    private final Pose point3Start = poseFactory.of(132.4682, 94.9774, 0);
    private final Pose point3 = poseFactory.of(86.8366, 30.2955, 90);
    private final Pose point3Control1 = poseFactory.of(126.1195, 32.3176, 0);
    private final Pose point4Start = poseFactory.of(86.8366, 30.2955, 90);
    private final Pose point4 = poseFactory.of(94.9229, 7.151, 270);
    private final Pose point5Start = poseFactory.of(94.9229, 7.151, 270);
    private final Pose point5 = poseFactory.of(89.6513, 30.3368, 90);
    private final Pose point6Start = poseFactory.of(89.6513, 30.3368, 90);
    private final Pose point6 = poseFactory.of(136.9605, 31.1643, 90);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                robot.Follow(path1()),
                robot.Follow(path2()),
                robot.Follow(path3()),
                robot.Follow(path4()),
                robot.Follow(path5()),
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
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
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
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }
}
