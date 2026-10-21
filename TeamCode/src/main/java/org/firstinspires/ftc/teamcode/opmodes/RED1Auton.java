package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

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

import android.media.audiofx.Visualizer;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class RED1Auton extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.357, 9.3461, 90);
    private final Pose path1 = poseFactory.of(6.476, 4.3865, 270);
    private final Pose path1Control1 = poseFactory.of(38.6332, 48.4793, 0);
    private final Pose point2Start = poseFactory.of(6.476, 4.3865, 270);
    private final Pose point2 = poseFactory.of(57.7391, 117.9705, 270);
    private final Pose point2Control1 = poseFactory.of(29.1539, 122.8461, 0);
    private final Pose point3Start = poseFactory.of(57.7391, 117.9705, 270);
    private final Pose point3 = poseFactory.of(48.9094, 132.345, 90);
    private final Pose point4Start = poseFactory.of(48.9094, 132.345, 90);
    private final Pose point4 = poseFactory.of(59.2347, 17.1114, 90);
    private final Pose point4Control1 = poseFactory.of(92.4793, 58.4705, 0);
    private final Pose point5Start = poseFactory.of(59.2347, 17.1114, 90);
    private final Pose point5 = poseFactory.of(94.0666, 7.6485, 270);
    private final Pose point5Control1 = poseFactory.of(85.9913, 24.0884, 0);
    private final Pose point6Start = poseFactory.of(94.0666, 7.6485, 270);
    private final Pose point6 = poseFactory.of(60.4312, 117.5873, 270);
    private final Pose point7 = poseFactory.of(6.2828, 108.5546, 9.4706);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, path5()),
                follow(follower, path6()),
                follow(follower, path7())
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
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.curve(point5Start, point5Control1, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    public Path path7() {
        return Paths.line(point6, point7).reverseTangent();
    }
}