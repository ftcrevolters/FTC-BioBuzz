package org.firstinspires.ftc.teamcode.opmodes;


import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;

import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;


import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "blueNear/redFar", group = "Autonomous")
public class blueNear3 extends OpMode {


    private Robot robot;

    Limelight3A limelight;

    boolean toStart = true;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(79, 7, 90);
    private final Pose nearShoot = poseFactory.of(80, 23, 90);
    private final Pose flowerStart = poseFactory.of(80, 23, 270);
    // flower: 90, 11, 270
    private final Pose nearFlower = poseFactory.of(92, 12, 270);
    private final Pose nearFlowerCurve = poseFactory.of(100, 35, 270);

    private final Pose shootStart = poseFactory.of(92, 20, 270);

    private final Pose park = poseFactory.of(125, 24, 90);
    public Path toNearShoot() {
        return Paths.line(start, nearShoot).linear(start, nearShoot);
    }

    public Path toNearFlower() {
        return Paths.curve(flowerStart, nearFlowerCurve, nearFlower).linear(flowerStart, nearFlower);
    }
    public Path pullPollen() {
        return Paths.line(nearFlower, shootStart).linear(nearFlower, shootStart);
    }

    public Path toNearShoot2() { return Paths.line(shootStart, nearShoot).linear(shootStart, nearShoot); }

    public Path toPark() {
        return Paths.line(nearShoot, park).linear(nearShoot, park);
    }

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
// Stop are near side shooting point
                parallel(
                        robot.depositCommand.startDeposit(1510),
                        robot.transferCommand.unblock(),
                        robot.Follow(toNearShoot())
                ),
                waitMs(2000),
// Shoot preload into the hive once we detect the hive is up
                parallel(
                        robot.intakeCommand.startIntake(0.9),
                        robot.transferCommand.startTransfer()
                ),
                waitMs(2000),
// Go get pollen from near flower
                parallel(
                        robot.transferCommand.block(),
                        robot.Follow(toNearFlower())
                ),
                waitMs(2000),
                robot.Follow(pullPollen()),
                waitMs(1000),
                parallel(
                        robot.Follow(toNearShoot2()),
                        robot.intakeCommand.stopIntake(),
                        robot.transferCommand.stopTransfer()
                ),
                waitMs(1000),
// Stop at the near hive shooting point
                parallel(
                        robot.transferCommand.unblock()
                ),
                waitMs(2000),
// Shoot into the hive at near side
                parallel(
                        robot.intakeCommand.startIntake(0.9),
                        robot.transferCommand.startTransfer()
                ),
                waitMs(2000),
// Go park
                robot.Follow(toPark())
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(hardwareMap, telemetry);
        robot.follower.setPose(start);
        robot.transferCommand.block().schedule();
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.setPollRateHz(100); // This sets how often we ask Limelight for data (100 times per second)
        limelight.pipelineSwitch(0); // blue
        limelight.start();














    }

    @Override
    public void init_loop() {
        Scheduler.execute();
    }

    @Override
    public void start() {
        schedule(robot.periodic());
        robot.intakeCommand.TakeFlower().schedule();
        // schedule(autoRoutine());
    }

    @Override
    public void loop() {
        Scheduler.execute();
        robot.periodic();
        LLResult result = limelight.getLatestResult();
        if(result != null && result.isValid() && toStart){
            schedule(autoRoutine());
            toStart = false;
        }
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
