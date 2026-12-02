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


    private final Pose start = poseFactory.of(82.2699, 132.6963, 270);
    private final Pose shoot = poseFactory.of(82.2699, 124.6963, 270);
    private final Pose point1 = poseFactory.of(133.1734, 133, 90);
    private final Pose point1Control1 = poseFactory.of(113.9366, 115.3903, 0);
    private final Pose point2Start = poseFactory.of(133.1734, 130.1799, 90);
    private final Pose point2 = poseFactory.of(82.2699, 124.7239, 270);
    private final Pose point2Control1 = poseFactory.of(102.1597, 107.9, 0);
    private final Pose point3Start = poseFactory.of(80.2871, 133.7239, 270);
    private final Pose point3 = poseFactory.of(85.4535, 28.6583, 90);
    private final Pose point3Control1 = poseFactory.of(64.4338, 30.52, 0);
    private final Pose point4Start = poseFactory.of(85.4535, 28.6583, 90);
    private final Pose point4 = poseFactory.of(94.7068, 10.1334, 270);
    private final Pose point5Start = poseFactory.of(94.7068, 10.1334, 270);
    private final Pose point5 = poseFactory.of(84.4061, 31.5328, 90);
    private final Pose point6Start = poseFactory.of(84.4061, 31.5328, 90);
    private final Pose point6 = poseFactory.of(128, 38.62, 0);

    public Path path1() {
        return Paths.curve(shoot, point1Control1, point1).linear(start, point1);
    }


    public Path path2shoot() {
        return Paths.line(start, shoot).linear(start, shoot);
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



    private Command autoRoutine() {
        return sequential(
                robot.Follow(path2shoot()),
                robot.transferCommand.block(),
                robot.depositCommand.startDeposit(),
                waitMs(5000),
                robot.intakeCommand.startIntake(),
                robot.transferCommand.unblock(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.Follow(path1()),
                waitMs(3000),
                robot.Follow(path2()),
                robot.intakeCommand.TakeFlower(),
                robot.transferCommand.unblock(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.Follow(path3()),
                waitMs(2000),
                robot.intakeCommand.RaiseFlower(),
                robot.Follow(path4()),
                robot.transferCommand.unblock(),
                waitMs(2000),
                robot.transferCommand.block(),
                robot.intakeCommand.TakeFlower(),
                robot.Follow(path5()),
                robot.Follow(path6()),
                robot.transferCommand.unblock(),
                waitMs(2000),
                robot.transferCommand.endShoot()

        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(hardwareMap, telemetry);
        robot.setPose(start);


    }
    @Override
    public void init_loop(){
        Scheduler.execute();
        robot.transferCommand.block().schedule();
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
        schedule(robot.periodic());
        schedule(autoRoutine());

    }

    @Override
    public void loop() {
        Scheduler.execute();
        robot.periodic();
        // add your other methods needed in the loop here

        telemetry.addData("X", robot.follower.pose().x());
        telemetry.addData("Y", robot.follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(robot.follower.pose().heading()));
        telemetry.addData("Follower Mode", robot.follower.mode());
        telemetry.update();
    }
}
