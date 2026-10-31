package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous(name = "Red2Auton", group = "Autonomous")
public class Red2Auton extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59.2027, 133.1955, 270);
    private final Pose startToFirst = poseFactory.of(59.4938, 117.5226, 270);
    private final Pose firstToSecondStart = poseFactory.of(59.4938, 117.5226, 270);
    private final Pose firstToSecond = poseFactory.of(47.797, 133.6751, 90);
    private final Pose secondToThirdStart = poseFactory.of(47.797, 133.6751, 270);
    private final Pose secondToThird = poseFactory.of(10.3853, 46.6068, 180);
    private final Pose secondToThirdControl1 = poseFactory.of(15.3251, 98.0401, 0);
    private final Pose thirdToFourthStart = poseFactory.of(10.3853, 46.6068, 180);
    private final Pose thirdToFourth = poseFactory.of(58.3331, 107.4303, 270);
    private final Pose thirdToFourthControl1 = poseFactory.of(22.6924, 126.6214, 0);
    private final Pose fourthToParkStart = poseFactory.of(58.3331, 107.4303, 270);
    private final Pose fourthToPark = poseFactory.of(9.4784, 108.6605, 180);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, startToFirst()),
                follow(follower, firstToSecond()),
                follow(follower, secondToThird()),
                follow(follower, thirdToFourth()),
                follow(follower, fourthToPark())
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

    public Path startToFirst() {
        return Paths.line(start, startToFirst).linear(start, startToFirst);
    }

    public Path firstToSecond() {
        return Paths.line(firstToSecondStart, firstToSecond).linear(firstToSecondStart, firstToSecond);
    }

    public Path secondToThird() {
        return Paths.curve(secondToThirdStart, secondToThirdControl1, secondToThird).linear(secondToThirdStart, secondToThird);
    }

    public Path thirdToFourth() {
        return Paths.curve(thirdToFourthStart, thirdToFourthControl1, thirdToFourth).linear(thirdToFourthStart, thirdToFourth);
    }

    public Path fourthToPark() {
        return Paths.line(fourthToParkStart, fourthToPark).linear(fourthToParkStart, fourthToPark);
    }
}
