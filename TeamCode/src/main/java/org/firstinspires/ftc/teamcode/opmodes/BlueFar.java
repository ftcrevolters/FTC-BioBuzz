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

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.api.Paths.path;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "blue-far", group = "Autonomous")
public class BlueFar extends OpMode {
    private Robot robot;
    Limelight3A limelight;

    // Poses
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(82, 132, 270);
    private final Pose farShoot = poseFactory.of(82, 116, 270);

    private final Pose nearFlower = poseFactory.of(96, 18, 270);
    private final Pose nearShoot = poseFactory.of(82, 25, 90);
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

    public Command shoot(){
        LLResult result = limelight.getLatestResult();
        if (result != null && result.isValid()) {
            robot.intakeCommand.startIntake(0.7);
            robot.transferCommand.startTransfer();
        }
        return null;
    }
    private Command autoRoutine() {
        return sequential(
                // Start flywheel
                parallel(
                    robot.depositCommand.startDeposit(1510),
                    robot.Follow(toFarShoot())
                ),

                waitMs(1000),

                // Start shooting at far end
                robot.transferCommand.unblock(),
                waitMs(2000),
                shoot(),
                waitMs(3000),

                // Go to flower near end
                parallel(
                    robot.Follow(toNearFlower()),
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

                robot.Follow(toNearShoot()),
                robot.transferCommand.unblock(),
                waitMs(1000),
                shoot(),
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
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.setPollRateHz(100); // This sets how often we ask Limelight for data (100 times per second)
        limelight.pipelineSwitch(0); // blue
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
