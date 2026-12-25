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
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "Red Near", group = "Autonomous")
public class RedNear extends OpMode {
    private Robot robot;

    // Poses
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose start = poseFactory.of(60, 10, 90);
    private final Pose nearShoot = poseFactory.of(60, 25, 90);

    private final Pose farFlower = poseFactory.of(48, 132, 90);
    private final Pose farShoot = poseFactory.of(60, 116, 270);
    private final Pose toNearFlowerControl = poseFactory.of(65, 78, 0);

    private final Pose park = poseFactory.of(11, 120, 270);

    public Path toNearShoot() {
        return Paths.line(start, nearShoot).constant(nearShoot);
    }

    public Path toFarFlower() {
        return Paths.curve(nearShoot, toNearFlowerControl, farFlower).linear(start, farFlower);
    }
    public Path toFarShoot() {
        return Paths.line(farFlower, farShoot).linear(start, farShoot);
    }

    public Path toPark() {
        return Paths.line(farShoot, park).constant(park);
    }

    private Command autoRoutine() {
        return sequential(
                // Start flywheel
                parallel(
                        robot.depositCommand.startDeposit(1510),
                        robot.Follow(toNearShoot())
                ),

                waitMs(1000),

                // Start shooting at far end
                robot.transferCommand.unblock(),
                waitMs(2000),

                parallel(
                        robot.intakeCommand.startIntake(0.7),
                        robot.transferCommand.startTransfer()
                ),
                waitMs(3000),

                // Go to flower near end
                parallel(
                        robot.Follow(toFarFlower()),
                        robot.intakeCommand.stopIntake(),
                        robot.transferCommand.stopTransfer(),
                        robot.transferCommand.block(),
                        robot.intakeCommand.TakeFlower()
                ),

                // Start flower intake
                parallel(
                        robot.intakeCommand.startIntake(0.7),
                        robot.transferCommand.startTransfer()
                ),
                waitMs(4000),

//              // rotate back and shoot
                parallel(
                        robot.intakeCommand.stopIntake(),
                        robot.transferCommand.stopTransfer()
                ),

                robot.Follow(toFarShoot()),
                robot.transferCommand.unblock(),
                waitMs(1000),
                parallel(
                        robot.intakeCommand.startIntake(0.7),
                        robot.transferCommand.startTransfer()
                ),
//              // Go to Park
                waitMs(2000),
                robot.Follow(toPark())
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(hardwareMap, telemetry);
        robot.follower.setPose(start);
        robot.transferCommand.block().schedule();
        robot.intakeCommand.RaiseFlower().schedule();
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
