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
import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.robot.Robot;

@Autonomous
public class Blue2 extends OpMode {
    private Robot robot;


    // Poses
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(84, 132, 270);
    private final Pose path1 = poseFactory.of(131.7091, 130.2231, 90);
    private final Pose path1Control1 = poseFactory.of(90, 80, 0);
    private final Pose point2Start = poseFactory.of(131.7091, 130.2231, 90);
    private final Pose point2 = poseFactory.of(85.5386, 15.2371, 90);
    private final Pose point2Control1 = poseFactory.of(132.8481, 24.9474, 0);
    private final Pose point3Start = poseFactory.of(85.5386, 15.2371, 270);
    private final Pose point3 = poseFactory.of(94.3884, 10.0319, 270);
    private final Pose point4Start = poseFactory.of(94.3884, 10.0319, 90);
    private final Pose point4 = poseFactory.of(84.0164, 104.1706, 270);
    private final Pose point4Control1 = poseFactory.of(75.2208, 47.3143, 0);
    private final Pose point5 = poseFactory.of(130.5012, 94.0035, 0);
    private final Pose point6 = poseFactory.of(131.4165, 38.7947, 90.9498);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.line(point4, point5).constant(point5);
    }

    public Path path6() {
        return Paths.line(point5, point6).reverseTangent();
    }


    private Command autoRoutine() {
        return sequential(
                robot.Follow(path1()),
                robot.Follow(path2()),
                robot.Follow(path3()),
                robot.Follow(path4()),
                robot.Follow(path5()),
                robot.Follow(path6())

                //follow(follower, secondToThird()),
                //follow(follower, thirdToFourth()),
                //follow(follower, fourthToPark())
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(hardwareMap);
        robot.setPose(start);
        schedule(robot.periodic());

    }
    @Override
    public void init_loop(){
        Scheduler.execute();
        //robot.periodic();
//        schedule(robot.periodic());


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

        telemetry.addData("X", robot.follower.pose().x());
        telemetry.addData("Y", robot.follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(robot.follower.pose().heading()));
        telemetry.addData("Follower Mode", robot.follower.mode());
        telemetry.update();
    }
}
