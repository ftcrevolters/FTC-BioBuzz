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

@Autonomous(name = "Red2", group = "Autonomous")
public class Red2 extends LinearOpMode {

    private Follower follower;

    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59.7688, 133.2056, 270);
    private final Pose path1 = poseFactory.of(59.0625, 23.6528, 90);
    private final Pose path1Control1 = poseFactory.of(77.6758, 67.3967, 0);
    private final Pose point2Start = poseFactory.of(59.0625, 23.6528, 90);
    private final Pose point2 = poseFactory.of(7.4157, 9.1687, 270);
    private final Pose point2Control1 = poseFactory.of(21.8822, 39.0207, 0);
    private final Pose point3Start = poseFactory.of(7.4157, 9.1687, 270);
    private final Pose point3 = poseFactory.of(59.3728, 118.6507, 270);
    private final Pose point3Control1 = poseFactory.of(27.565, 140.219, 0);
    private final Pose point4Start = poseFactory.of(59.3728, 118.6507, 270);
    private final Pose point4 = poseFactory.of(9.9205, 46.4252, 180);
    private final Pose point4Control1 = poseFactory.of(20.0519, 117.1368, 0);
    private final Pose point5Start = poseFactory.of(9.9205, 46.4252, 180);
    private final Pose point5 = poseFactory.of(8.1861, 97.731, 180);
    private final Pose point5Control1 = poseFactory.of(27.341, 105.0199, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                robot.Follow(path1()),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.Follow(path2()),
                robot.intakeCommand.startIntake(),
                robot.depositCommand.startDeposit(),
                robot.Follow(path3()),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.Follow(path4()),
                robot.intakeCommand.TakeFlower(),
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
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.curve(point5Start, point5Control1, point5).linear(point5Start, point5);
    }
}
