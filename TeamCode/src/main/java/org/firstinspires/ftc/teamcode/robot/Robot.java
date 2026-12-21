package org.firstinspires.ftc.teamcode.robot;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.commands.depositCommand;
import org.firstinspires.ftc.teamcode.commands.transferCommand;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.commands.intakeCommand;

public class Robot {
    public Follower follower;
    public final PoseFactory poseFactory = PoseFactory.degrees();
    public final Pose start = poseFactory.of(82.2699, 132.6963, 270);
    public intakeCommand intakeCommand;
    public depositCommand depositCommand;
    public transferCommand transferCommand;
    // All 4 Hive options
    public static double hiveX;
    public static double hiveY;
    public static double xdis;
    public static double ydis;
    public Telemetry localtelemetry;
    public enum HiveTarget {
        HIVE_RED_FRONT, // (47.27, 62.60)
        HIVE_RED_BACK, // (47.27, 81.40)
        HIVE_BLUE_FRONT, // (96.73, 62.60)
        HIVE_BLUE_BACK  // (96.73, 81.40)
    }

    public static double[] getTargetCoordinates(HiveTarget hive) {
        switch (hive) {
            case HIVE_RED_FRONT:
                hiveX = 47.27;
                hiveY = 62.60;
                return new double[] { 47.27, 62.60 };
            case HIVE_RED_BACK:
                hiveX = 47.27;
                hiveY = 81.40;
                return new double[] { 47.27, 81.40 };
            case HIVE_BLUE_FRONT:
                hiveX = 96.73;
                hiveY = 62.60;
                return new double[] { 96.73, 62.60 };
            case HIVE_BLUE_BACK:
                hiveX = 96.73;
                hiveY = 81.40;
                return new double[] { 96.73, 81.40 };
            default:
                hiveX = 47.27;
                hiveY = 62.60;
                return new double[] { 47.27, 62.60 };
        }
    }
    public Robot(HardwareMap hardwareMap, Telemetry telemetry){
        this.intakeCommand = new intakeCommand(hardwareMap, telemetry);
        this.depositCommand = new depositCommand(hardwareMap, telemetry);
        this.transferCommand = new transferCommand(hardwareMap, telemetry);
        follower = Constants.create(hardwareMap);
        this.localtelemetry = telemetry;
    }
    public Command Follow(Path path)
    {
        return follow(follower,path);
    }

    public Command periodic(){
        //return infinite(() -> depositCommand.periodic());
        return infinite(this::update);
    }

    public void setPose(Pose pose){
        follower.setPose(pose);
    }

    public void drive(double forward, double lateral, double turn)
    {
        follower.manual(forward, lateral, turn);
    }
   // private static final double TURN_KP = 1.5; // tune this
   // private static final double DEADBAND = Math.toRadians(2);
   // public boolean turnToHeading() {
     //   Pose p = follower.pose(); // fresh every call
       // double targetRadians = Math.toRadians(turnValue(p.x(), p.y()));
       // double error = targetRadians - p.heading();
       // error = Math.atan2(Math.sin(error), Math.cos(error));
      //  if (Math.abs(error) < DEADBAND) {
        //    follower.manual(0, 0, 0);
        //    return true;
      //  }
       // double turn = Math.max(-1, Math.min(1, TURN_KP * error));
       // follower.manual(0, 0, turn);
       // return false;
   // }
    public void turn(Pose current){
        // Delta Angle in degree
        double deltaAngle = Math.toDegrees(
                Math.atan((hiveY - current.y())/(hiveX - current.x()))
        );

        Pose target = poseFactory.of(current.x(), current.y(), deltaAngle*-1);

        follower.hold(target);
        follower.update();
        waitMs(4000);
    }
//    public double turnValue(double x, double y){
//        return depositCommand.turnVal(x, y);
//    }

    public void update(){
        follower.update();
        intakeCommand.periodic();
        depositCommand.periodic();
    }
}
