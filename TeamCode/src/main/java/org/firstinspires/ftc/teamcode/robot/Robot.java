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

    public configPose configPose;

    // All 4 Hive options
    public static double hiveX;
    public static double hiveY;
    public Telemetry localtelemetry;
    public enum HiveTarget {
        HIVE_RED_FRONT, //
        HIVE_RED_BACK, //
        HIVE_BLUE_FRONT, //
        HIVE_BLUE_BACK  //
    }

    public static double[] getTargetCoordinates(HiveTarget hive) {
        switch (hive) {
            case HIVE_RED_FRONT:
                hiveX = 60;
                hiveY = 60;
                return new double[] { 60, 60 };
            case HIVE_RED_BACK:
                hiveX = 60;
                hiveY = 84;
                return new double[] { 60, 84 };
            case HIVE_BLUE_FRONT:
                hiveX = 84;
                hiveY = 60;
                return new double[] { 84, 60 };
            case HIVE_BLUE_BACK:
                hiveX = 84;
                hiveY = 84;
                return new double[] { 84, 84 };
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
        configPose = new configPose(this);
    }
    public Command Follow(Path path)
    {
        return follow(follower,path);
    }

    public Command periodic()
    {
        return infinite(this::update);
    }

    public void setPose(double x, double y, double heading){
        follower.setPose(poseFactory.of(x,y,heading));
    }

    public void drive(double forward, double lateral, double turn)
    {
        follower.manual(forward, lateral, turn);
    }
    public void update(){
        follower.update();
        intakeCommand.periodic();
        depositCommand.periodic();
    }
}
