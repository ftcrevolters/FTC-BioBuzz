package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.api.Paths;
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


    // Poses
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(84, 132, 270);
    private final Pose path1 = poseFactory.of(126, 128, 90);
    private final Pose point2Start = poseFactory.of(126, 128, 90);
    private final Pose point2 = poseFactory.of(87.0895, 30.6179, 90);
    private final Pose point2Control1 = poseFactory.of(110.0087, 84.8777, 0);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }



    private Command autoRoutine() {
        return sequential(
                robot.Follow(path1()),
                robot.Follow(path2())
//                robot.Follow(path3()),
//                robot.Follow(path4())
//                robot.Follow(path5())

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
