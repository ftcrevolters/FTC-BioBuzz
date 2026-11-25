package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.robot.Robot;
import com.pedropathing.ivy.commands.Commands;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.api.Paths.path;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous (name = "blue1" ,group = "Autonomous")

public class Blue1 extends OpMode{
    private Robot robot;


    // Poses
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(80.6638, 6.7611, -90);
    private final Pose point1 = poseFactory.of(86.4857, 110.4828, -90);
    private final Pose point1Control1 = poseFactory.of(56.3605, 42.8462, 0);
    private final Pose path2Start = poseFactory.of(86.4857, 110.4828, 0);
    private final Pose path2 = poseFactory.of(123.8339, 127.423, 0);
    private final Pose point3Start = poseFactory.of(123.8339, 127.423, 0);
    private final Pose point3 = poseFactory.of(87.4506, 34.0465, 99);
    private final Pose point3Control1 = poseFactory.of(113.0858, 15.6631, 0);
    private final Pose point4Start = poseFactory.of(87.4506, 34.0465, 0);
    private final Pose point4 = poseFactory.of(95.1016, 9.2704, -90);
    private final Pose point5Start = poseFactory.of(95.1016, 9.2704, 0);
    private final Pose point5 = poseFactory.of(87.231, 34.4728, 90);
    private final Pose point6Start = poseFactory.of(87.231, 34.4728, 0);
    private final Pose point6 = poseFactory.of(130.4707, 34.0079, 270);
    private final Pose point6Control1 = poseFactory.of(102.4306, 26.759, 0);

    public Path path1() {
        return Paths.curve(start, point1Control1, point1).linear(start, point1);
    }

    public Path path2() {
        return Paths.line(path2Start, path2).linear(path2Start, path2);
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
        return Paths.curve(point6Start, point6Control1, point6).linear(point6Start, point6);
    }


    private Command autoRoutine() {
        return sequential(
                robot.intakeCommand.startIntake(),
                robot.depositCommand.startDeposit(),
                waitMs(1000),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.Follow(path1()),
                robot.Follow(path2()),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(path3()),
                robot.Follow(path4()),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.Follow(path5()),
                robot.Follow(path6())


                //follow(follower, secondToThird()),
                //follow(follower, thirdToFourth()),
                //follow(follower, fourthToPark())
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(hardwareMap, telemetry);
        robot.setPose(start);
        schedule(robot.periodic());

    }
    @Override
    public void init_loop(){
        Scheduler.execute();
        //robot.periodic();
//        schedule(robot.periodic());


        //telemetry.addData("X", robot.pose().x());
        //telemetry.addData("Y", follower.pose().y());
        //telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        //telemetry.addData("Follower Mode", follower.mode());
        //telemetry.update();

    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        Scheduler.execute();
        // add your other methods needed in the loop here

        telemetry.addData("X", robot.follower.pose().x());
        telemetry.addData("Y", robot.follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(robot.follower.pose().heading()));
        telemetry.addData("Follower Mode", robot.follower.mode());
        telemetry.update();
    }
}
