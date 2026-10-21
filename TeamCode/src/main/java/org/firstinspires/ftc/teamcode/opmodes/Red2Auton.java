package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.api.Paths.*;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous
public class Red2Auton extends LinearOpMode {
    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59.2027, 133.1955, 270);
    private final Pose path1 = poseFactory.of(59.4938, 117.5226, 270);
    private final Pose point2Start = poseFactory.of(59.4938, 117.5226, 270);
    private final Pose point2 = poseFactory.of(47.4053, 130.3457, 90);
    private final Pose point3Start = poseFactory.of(47.4053, 130.3457, 90);
    private final Pose point3 = poseFactory.of(59.2912, 114.8385, 270);
    private final Pose point4 = poseFactory.of(17.6317, 49.9362, 92.4783);
    private final Pose point4Control1 = poseFactory.of(15.3251, 98.0401, 0);
    private final Pose point5Start = poseFactory.of(17.6317, 49.9362, 180);
    private final Pose point5 = poseFactory.of(11.5005, 48.899, 180);
    private final Pose point6 = poseFactory.of(57.3539, 120.7479, 171.0255);
    private final Pose point6Control1 = poseFactory.of(22.6924, 126.6214, 0);
    private final Pose point7Start = poseFactory.of(57.3539, 120.7479, 180);
    private final Pose point7 = poseFactory.of(58.4928, 112.9897, 270);
    private final Pose point8Start = poseFactory.of(58.4928, 112.9897, 270);
    private final Pose point8 = poseFactory.of(9.4784, 108.6605, 180);

    public Path path1() {
        return line(start, path1).linear(start, path1);

    }

    public Path path2() {
        return line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return curve(point3, point4Control1, point4).reverseTangent();
    }

    public Path path5() {
        return line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return curve(point5, point6Control1, point6).reverseTangent();
    }

    public Path path7() {
        return line(point7Start, point7).linear(point7Start, point7);
    }

    public Path path8() {
        return line(point8Start, point8).linear(point8Start, point8);
    }

    public Command autoRoutine() {
        return sequential(
                robot.Follow(path1()),
                robot.Follow(path2()),
                robot.Follow(path3()),
                robot.Follow(path4()),
                robot.Follow(path5()),
                robot.Follow(path6()),
                robot.Follow(path7()),
                robot.Follow(path8())

        );
    }
    @Override
    public void runOpMode() {
        Scheduler.reset();
        Follower follower = Constants.create(hardwareMap);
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




