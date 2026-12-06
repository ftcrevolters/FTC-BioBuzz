package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.robot.Robot;

public class Blue_Auton_Loading {
    private Robot robot;
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(83.5637, 138.1033, 270);
    private final Pose path1End = poseFactory.of(83.5686, 117.7387, 270);
    private final Pose point2Start = poseFactory.of(83.5686, 117.7387, 270);
    private final Pose point2 = poseFactory.of(136.1497, 34.8503, 270);
    private final Pose point2Control1 = poseFactory.of(125.5814, 101.0735, 0);

    public Blue_Auton_Loading(Robot robot, Follower follower) {
        this.robot = robot;
        this.follower = follower;
    }

    public Command autoRoutine() {
        return sequential(
                robot.depositCommand.startDeposit(0.7),
                waitMs(1000),
                follow(follower, path1()),
                robot.transferCommand.unblock(),
                follow(follower, path2())
        );
    }

    public Path path1() {
        return Paths.line(start, path1End).linear(start, path1End);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }