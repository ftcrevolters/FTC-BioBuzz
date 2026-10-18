package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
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
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous
public class ExampleAuto extends OpMode {
    private Robot robot;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    // Poses
    private final Pose startPose = poseFactory.of(84, 132, 270);

    private final Pose firstPose = poseFactory.of(128.6, 126.1, 270);

    private final Pose secondPose = poseFactory.of(83, 22, 270);
    private final Pose controlPose1 = poseFactory.of(103.24454148471617, 121.04257641921396, 0);

    private final Pose controlPose2 = poseFactory.of(128.18777292576416, 55.27620087336244, 0);

    private final Pose thirdPose = poseFactory.of(96, 12, 270);

    private final Pose fourthPose = poseFactory.of(84, 12, 90);
    private final Pose parkPose = poseFactory.of(48, 132, 180);

    // Path methods
    private Path startToFirst(){
        return line(startPose, firstPose).linear(startPose, firstPose);
    }

    private Path firstToSecond(){
        //return line(firstPose, secondPose).linear(firstPose, secondPose);
        return curve(firstPose, controlPose1, secondPose).linear(firstPose, secondPose);

    }

    private Path secondToThird(){
        return line(secondPose, thirdPose).linear(secondPose, thirdPose);
    }

    private Path thirdToFourth(){
        return line(thirdPose, fourthPose).linear(thirdPose, fourthPose);
    }
    private Path fourthToPark(){
        return line(fourthPose, parkPose).linear(fourthPose, parkPose);
    }



    private Command autoRoutine() {
        return sequential(
                robot.Follow(startToFirst()),
                robot.Follow(firstToSecond()),
                robot.Follow(secondToThird()),
                robot.Follow(thirdToFourth()),
                robot.Follow(fourthToPark())

                //follow(follower, secondToThird()),
                //follow(follower, thirdToFourth()),
                //follow(follower, fourthToPark())
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(hardwareMap);
        robot.setPose(startPose);
        schedule(robot.periodic());

    }
    @Override
    public void init_loop(){
        //robot.periodic();
        schedule(robot.periodic());


        //telemetry.addData("X", robot.pose().x());
        //telemetry.addData("Y", follower.pose().y());
        //telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        //telemetry.addData("Follower Mode", follower.mode());
        //telemetry.update();

    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        Scheduler.execute();
        // add your other methods needed in the loop here

        //telemetry.addData("X", follower.pose().x());
       // telemetry.addData("Y", follower.pose().y());
        //telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
       // telemetry.addData("Follower Mode", follower.mode());
        //telemetry.update();
    }
}
