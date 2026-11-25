package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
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
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "blue2", group = "Autonomous")
public class Blue2 extends OpMode {
    private Robot robot;


    // Poses
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(84.0295, 132, 270);
    private final Pose point1 = poseFactory.of(131.2567, 131.0079, 90);
    private final Pose point1Control1 = poseFactory.of(107.0138, 120.6425, 0);
    private final Pose point2Start = poseFactory.of(131.2567, 131.0079, 90);
    private final Pose point2 = poseFactory.of(83.0154, 19.6871, 90);
    private final Pose point2Control1 = poseFactory.of(121.8152, 32.359, 0);
    private final Pose point3Start = poseFactory.of(83.0154, 19.6871, 90);
    private final Pose point3 = poseFactory.of(94.382, 9.3439, 270);
    private final Pose point4Start = poseFactory.of(94.382, 9.3439, 270);
    private final Pose point4 = poseFactory.of(84.9563, 1%10.0062, 270);
    private final Pose point4Control1 = poseFactory.of(141.5, 93.4899, 0);
    private final Pose point5Start = poseFactory.of(84.9563, 110.0062, 270);
    private final Pose point5 = poseFactory.of(132.3066, 94.417, 0);
    private final Pose point6Start = poseFactory.of(132.3066, 94.417, 0);
    private final Pose point6 = poseFactory.of(83.9747, 25.3017, 90);
    private final Pose point6Control1 = poseFactory.of(118.9675, 25.4471, 0);
    private final Pose point7Start = poseFactory.of(83.9747, 25.3017, 90);
    private final Pose point7 = poseFactory.of(134.0549, 27.323, 0);

    public Path path1() {
        return Paths.curve(start, point1Control1, point1).linear(start, point1);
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
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.curve(point6Start, point6Control1, point6).linear(point6Start, point6);
    }

    public Path path7() {
        return Paths.line(point7Start, point7).linear(point7Start, point7);
    }


    private Command autoRoutine() {
        return sequential(
                robot.depositCommand.startDeposit(),
                robot.intakeCommand.startIntake(),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.Follow(path1()),
                robot.Follow(path2()),
                robot.intakeCommand.TakeFlower(),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.Follow(path3()),
                waitMs(2000),
                robot.intakeCommand.RaiseFlower(),
                robot.Follow(path4()),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(path5()),
                robot.Follow(path6()),
                robot.transferCommand.startShoot(),
                waitMs(2000),
                robot.transferCommand.endShoot(),
                robot.Follow(path7())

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
