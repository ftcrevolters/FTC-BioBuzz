package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "blue-far/red-near", group = "Autonomous")
public class BlueFar extends OpMode {
    private Robot robot;

    // Poses
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(82, 132, 270);
    private final Pose farShoot = poseFactory.of(82, 116, 270);

    private final Pose nearFlower = poseFactory.of(92, 12, 270);
    private final Pose nearShoot = poseFactory.of(80, 23, 90);
    private final Pose startNearShoot = poseFactory.of(92, 36, 90);
    private final Pose toNearFlowerControl = poseFactory.of(65, 78, 0);

    private final Pose park = poseFactory.of(130, 25, 90);

    public Path toFarShoot() {
        return Paths.line(start, farShoot).linear(start, farShoot);
    }

    public Path toNearFlower() {
        return Paths.curve(farShoot, toNearFlowerControl, nearFlower).linear(start, nearFlower);
    }
    public Path pullPollen() {
        return Paths.line(nearFlower, startNearShoot).linear(nearFlower, startNearShoot);
    }


    public Path toNearShoot() {
        return Paths.line(startNearShoot, nearShoot).constant(nearShoot);
    }

    public Path toPark() {
        return Paths.line(nearShoot, park).constant(park);
    }
    private Command autoRoutine() {
        return sequential(
                // Start flywheel
                parallel(
                    robot.depositCommand.startDeposit(1510),
                    robot.intakeCommand.TakeFlower(),
                    robot.transferCommand.unblock(),
                    robot.Follow(toFarShoot())
                ),

                waitMs(1000),
                // Start shooting at far end
                robot.transferCommand.unblock(),
                waitMs(2000),
                // Start shooting at far end
                parallel(robot.intakeCommand.startIntake(0.7),
                        robot.transferCommand.startTransfer()),
                waitMs(3000),

                // Go to flower near end
                parallel(
                    robot.Follow(toNearFlower()),
                    robot.transferCommand.block(),
                    robot.intakeCommand.TakeFlower()
                ),
                waitMs(1500),

                // Start flower intake
                parallel(
                    robot.intakeCommand.startIntake(0.7),
                    robot.transferCommand.startTransfer(),
                    robot.Follow(pullPollen())
                ),
                waitMs(2000),

//              // rotate back and shoot
                parallel(
                    robot.intakeCommand.stopIntake(),
                    robot.transferCommand.stopTransfer()
                ),

                parallel(
                robot.Follow(toNearShoot()),
                robot.transferCommand.unblock()
                        ),
                waitMs(2000),
                parallel(
                        robot.intakeCommand.startIntake(0.7),
                        robot.transferCommand.startTransfer()
                ),
                // Go to Park
                waitMs(3000),
                parallel(
                        robot.intakeCommand.stopIntake(),
                        robot.transferCommand.stopTransfer(),
                        robot.transferCommand.block()
                ),
                robot.Follow(toPark())
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(hardwareMap, telemetry);
        robot.follower.setPose(start);
        robot.transferCommand.block().schedule();
    }

    @Override
    public void init_loop() {
        Scheduler.execute();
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
        telemetry.addData("Motor speed,", robot.depositCommand.getVelocity());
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
