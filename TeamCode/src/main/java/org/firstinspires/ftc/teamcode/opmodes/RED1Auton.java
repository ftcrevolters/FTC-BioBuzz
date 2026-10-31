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

@Autonomous(name = "Red1", group = "Autonomous")
public class RED1Auton extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.1965, 9, 90);
    private final Pose path1 = poseFactory.of(7.9653, 9.8958, 270);
    private final Pose path1Control1 = poseFactory.of(38.3122, 25.4886, 0);
    private final Pose point2Start = poseFactory.of(7.9653, 9.8958, 270);
    private final Pose point2 = poseFactory.of(59.0399, 118.4031, 270);
    private final Pose point2Control1 = poseFactory.of(29.2913, 123.776, 0);
    private final Pose point3Start = poseFactory.of(59.0399, 118.4031, 270);
    private final Pose point3 = poseFactory.of(47.4659, 132.131, 90);
    private final Pose point4Start = poseFactory.of(47.4659, 132.131, 90);
    private final Pose point4 = poseFactory.of(56.5771, 118.5361, 270);
    private final Pose point5Start = poseFactory.of(56.5771, 118.5361, 270);
    private final Pose point5 = poseFactory.of(11.0763, 46.0001, 180);
    private final Pose point5Control1 = poseFactory.of(20.2421, 109.472, 0);
    private final Pose point6Start = poseFactory.of(11.0763, 46.0001, 180);
    private final Pose point6 = poseFactory.of(6.777, 102.6104, 180);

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
        return Paths.curve(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.curve(point6Start, point6).linear(point6Start, point6);
    }
    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, path5()),
                follow(follower, path6())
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

}