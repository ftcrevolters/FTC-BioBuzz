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

@Autonomous(name = "RedPark", group = "Autonomous")
public class RedPark extends LinearOpMode {

    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59.9306, 133.1882, 270);
    private final Pose point1 = poseFactory.of(8.0838, 115.8391, 180);
    private final Pose point1Control1 = poseFactory.of(45.7241, 95.1625, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                robot.Follow(path1())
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
}

