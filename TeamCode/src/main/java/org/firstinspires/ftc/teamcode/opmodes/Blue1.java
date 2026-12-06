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
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "Blue1", group = "Autonomous")
public class Blue1 extends OpMode {

    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(82.1716, 132.3451, 270);
    private final Pose path1 = poseFactory.of(82.0399, 129.3508, 270);
    private final Pose point2Start = poseFactory.of(82.0399, 129.3508, 270);
    private final Pose point2 = poseFactory.of(132.5508, 132.0587, 90);
    private final Pose point2Control1 = poseFactory.of(119.5565, 100.5109, 0);
    private final Pose point3Start = poseFactory.of(132.5508, 132.0587, 0);
    private final Pose point3 = poseFactory.of(85.4535, 28.6583, 90);
    private final Pose point3Control1 = poseFactory.of(108.6769, 23.7611, 0);
    private final Pose point4Start = poseFactory.of(85.4535, 28.6583, 0);
    private final Pose point4 = poseFactory.of(94.7068, 10.1334, 270);
    private final Pose point5Start = poseFactory.of(94.7068, 10.1334, 0);
    private final Pose point5 = poseFactory.of(84.4061, 31.5328, 90);
    private final Pose point6 = poseFactory.of(131.4111, 38.62, 8.5741);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                robot.depositCommand.startDeposit(0.7),
                robot.transferCommand.unblock(),
                waitMs(1000),
                robot.Follow(path1()),
                robot.transferCommand.unblock(),
                robot.intakeCommand.startIntake(),
                robot.Follow(path2()),
                robot.transferCommand.block(),
                robot.Follow(path3()),
                robot.transferCommand.unblock(),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.transferCommand.block(),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(path4()),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(path5()),
                robot.transferCommand.unblock(),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.Follow(path6())       );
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
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point5, point6).tangent();
    }

    @Override
    public void init()
    {
        Scheduler.reset();
        robot = new Robot(hardwareMap, telemetry);
        robot.setPose(start);
    }

    @Override
    public void init_loop()
    {
        Scheduler.execute();
        robot.transferCommand.block().schedule();
    }

    @Override
    public void loop()
    {
        Scheduler.execute();
        robot.periodic();
        // add your other methods needed in the loop here

        telemetry.addData("X", robot.follower.pose().x());
        telemetry.addData("Y", robot.follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(robot.follower.pose().heading()));
        telemetry.addData("Follower Mode", robot.follower.mode());
        telemetry.update();
    }

    @Override
    public void start()
    {
        schedule(robot.periodic());
        schedule(autoRoutine());
    }
}

