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
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "Red1", group = "Autonomous")
public class Red1 extends LinearOpMode {

    private Follower follower;
    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59.5375, 9.1792, 90);
    private final Pose path1 = poseFactory.of(7.4576, 9.2722, 270);
    private final Pose path1Control1 = poseFactory.of(35.1267, 28.2947, 0);
    private final Pose point2Start = poseFactory.of(7.4576, 9.2722, 270);
    private final Pose point2 = poseFactory.of(61.3608, 118.26, 270);
    private final Pose point2Control1 = poseFactory.of(33.812, 139.4466, 0);
    private final Pose point3Start = poseFactory.of(61.3608, 118.26, 270);
    private final Pose point3 = poseFactory.of(10.8935, 47.0933, 180);
    private final Pose point3Control1 = poseFactory.of(22.8513, 118.5439, 0);
    private final Pose point4Start = poseFactory.of(10.8935, 47.0933, 180);
    private final Pose point4 = poseFactory.of(9.1349, 97.0567, 180);
    private final Pose point4Control1 = poseFactory.of(18.4719, 85.4726, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.Follow(path1()),
                robot.intakeCommand.startIntake(),
                robot.depositCommand.startDeposit(),
                robot.Follow(path2()),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.Follow(path3()),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(path4())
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

}
