package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous(name = "Red1AutonPt2", group = "Autonomous")
public class Red1AutonPt2 extends LinearOpMode {

    private Follower follower;

    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.546, 10.1543, 90);
    private final Pose pathOne = poseFactory.of(10.1128, 9.6429, 270);
    private final Pose pathOneControl1 = poseFactory.of(35.184, 26.6353, 0);
    private final Pose pathTwoStart = poseFactory.of(10.1128, 9.6429, 270);
    private final Pose pathTwo = poseFactory.of(57.3393, 105.8541, 270);
    private final Pose pathTwoControl1 = poseFactory.of(21.935, 68.0844, 0);
    private final Pose pathTwoControl2 = poseFactory.of(34.7461, 126.6465, 0);
    private final Pose pathThreeStart = poseFactory.of(57.3393, 105.8541, 270);
    private final Pose pathThree = poseFactory.of(8.9558, 107.1453, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                robot.Follow(pathOne()),
                robot.Follow(pathTwo()),
                robot.Follow(pathThree())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path pathOne() {
        return Paths.curve(start, pathOneControl1, pathOne).linear(start, pathOne);
    }

    public Path pathTwo() {
        return Paths.curve(pathTwoStart, pathTwoControl1, pathTwoControl2, pathTwo).linear(pathTwoStart, pathTwo);
    }

    public Path pathThree() {
        return Paths.line(pathThreeStart, pathThree).linear(pathThreeStart, pathThree);
    }
}
