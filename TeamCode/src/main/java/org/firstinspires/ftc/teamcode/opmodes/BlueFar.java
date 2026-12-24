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

@Autonomous(name = "blue-far", group = "Autonomous")
public class BlueFar extends OpMode {
    private Robot robot;


    // Poses
    private final PoseFactory poseFactory = PoseFactory.degrees();
//
//    private final Pose start = poseFactory.of(82.2699, 132.6963, 270);
//    private final Pose shoot = poseFactory.of(82.2699, 117.6963, 270);
//    private final Pose point1 = poseFactory.of(131.63, 94.6, 0);
//    private final Pose point2Start = poseFactory.of(133.1734, 130.1799, 90);
//    private final Pose point2 = poseFactory.of(82.2699, 124.7239, 270);
//    private final Pose point2Control1 = poseFactory.of(102.1597, 107.9, 0);
//    private final Pose point3Start = poseFactory.of(80.2871, 133.7239, 270);
//    private final Pose point3 = poseFactory.of(85.4535, 28.6583, 90);
//    private final Pose point3Control1 = poseFactory.of(64.4338, 30.52, 0);
//    private final Pose point4Start = poseFactory.of(85.4535, 28.6583, 90);
//    private final Pose point4 = poseFactory.of(94.7068, 10.1334, 270);
//    private final Pose point5Start = poseFactory.of(94.7068, 10.1334, 270);
//    private final Pose point5 = poseFactory.of(84.4061, 31.5328, 90);
//    private final Pose point6Start = poseFactory.of(84.4061, 31.5328, 90);
//    private final Pose point6 = poseFactory.of(125, 38.62, 0);

    private final Pose start = poseFactory.of(82, 132, 270);
    private final Pose farShoot = poseFactory.of(82, 122, 270);

    private final Pose nearFlower = poseFactory.of(96, 18, 270);
    private final Pose nearShoot = poseFactory.of(82, 30, 90);
    private final Pose toNearFlowerControl = poseFactory.of(65, 78, 0);

    private final Pose park = poseFactory.of(130, 25, 90);

    public Path toFarShoot() {
        return Paths.line(start, farShoot).linear(start, farShoot);
    }

    public Path toNearFlower() {
        return Paths.curve(farShoot, toNearFlowerControl, nearFlower).linear(start, nearFlower);
    }

    public Path toNearShoot() {
        return Paths.line(nearFlower, nearShoot).constant(nearShoot);
    }

    public Path toPark() {
        return Paths.line(nearShoot, park).constant(park);
    }
    // public Path path1() {
    //        return Paths.curve(shoot, point1).linear(start, point1);
    //    }


//    public Path path2shoot() {
//        return Paths.line(start, shoot).linear(start, shoot);
//    }
//
//    public Path path2() {
//        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
//    }
//
//    public Path path3() {
//        return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
//    }
//
//    public Path path4() {
//        return Paths.line(point4Start, point4).linear(point4Start, point4);
//    }
//
//    public Path path5() {
//        return Paths.line(point5Start, point5).linear(point5Start, point5);
//    }
//
//    public Path path6() {
//        return Paths.line(point6Start, point6).linear(point6Start, point6);
//    }


    private Command autoRoutine() {
//        return sequential(
//                robot.intakeCommand.stopIntake(),
//                robot.depositCommand.startDeposit(1590),
//                waitMs(1000),
//                robot.Follow(path2shoot()),
//                robot.intakeCommand.TakeFlower(),
//                robot.intakeCommand.startIntake(),
//                waitMs(2000),
//                robot.Follow(path1()),
//                waitMs(400),
//                robot.intakeCommand.stopIntake(),
//                robot.Follow(path2()),
//                robot.intakeCommand.startIntake(),
//                waitMs(2000),
//                robot.Follow(path3()),
//                waitMs(700),
//                robot.intakeCommand.stopIntake(),
//                robot.Follow(path4()),
//                robot.intakeCommand.startIntake(),
//                waitMs(2000),
//                robot.Follow(path5()),
//                waitMs(700),
//                robot.intakeCommand.stopIntake(),
//                robot.Follow(path6()),
//                robot.intakeCommand.startIntake(),
//                waitMs(2000),
//                robot.intakeCommand.stopIntake()
//        );
        return sequential(
                // Start flywheel
                robot.depositCommand.startDeposit(1420),
                robot.Follow(toFarShoot()),
                waitMs(700),
                // Start shooting at far end
                robot.transferCommand.unblock(),
                waitMs(3000),
                robot.transferCommand.startShoot()
//                waitMs(1000),
//                // Go to flower near end
//                robot.Follow(toNearFlower()),
//                waitMs(700),
//                // Start flower intake
//                robot.transferCommand.block(),
//                robot.intakeCommand.startIntake(),
//                waitMs(1000),
//                // rotate back and shoot
//                robot.Follow(toNearShoot()),
//                robot.transferCommand.unblock(),
//                waitMs(700),
//                robot.transferCommand.startShoot(),
//                // Go to Park
//                waitMs(700),
//                robot.Follow(toPark())
                );
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(hardwareMap, telemetry);
        robot.setPose(start);
    }

    @Override
    public void init_loop() {
        Scheduler.execute();
        robot.transferCommand.block().schedule();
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

    @Override
    public void stop() {
        if (robot.follower != null) {
            PoseStorage.save(robot.follower.pose(),false);
        }
    }

}
