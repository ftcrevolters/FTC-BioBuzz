package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "BlueNear", group = "Autonomous")
public class BlueNear extends OpMode {

    private Robot robot;
    Limelight3A limelight;


    private final PoseFactory poseFactory = PoseFactory.degrees();

    // Poses & Control Points
    private final Pose start = poseFactory.of(81.7573, 8.9179, 90);
    private final Pose path1Target = poseFactory.of(81.7826, 25.8499, 90);
    private final Pose point2Start = poseFactory.of(81.7826, 25.8499, 90);
    private final Pose point2 = poseFactory.of(136.3962, 27.2377, 2);

    // Path definitions
    public Path path1() {
        return Paths.line(start, path1Target).linear(start, path1Target);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Start, point2).linear(point2Start, point2);
    }

    // Autonomous routine using Robot command wrappers
    public Command autoRoutine() {
        return sequential(
                robot.depositCommand.startDeposit(0.7),
                waitMs(12000),
                robot.Follow(path1()),
                robot.transferCommand.block(),
                robot.Follow(path2()),
                waitMs(7000)
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(hardwareMap, telemetry);
        robot.setPose(81.7573, 8.9179, 90);
    }

    @Override
    public void init_loop() {
        Scheduler.execute();
        robot.transferCommand.block().schedule();
    }

    @Override
    public void start() {
        // Removed redundant schedule(robot.periodic()) since loop() handles it
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        Scheduler.execute();
        robot.periodic(); // Updates robot subsystems and follower

        // Telemetry feedback
        telemetry.addData("X", robot.follower.pose().x());
        telemetry.addData("Y", robot.follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(robot.follower.pose().heading()));
        telemetry.addData("Follower Mode", robot.follower.mode());
        telemetry.update();
    }
}