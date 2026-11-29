package org.firstinspires.ftc.teamcode.robot;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.commands.depositCommand;
import org.firstinspires.ftc.teamcode.commands.transferCommand;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.commands.intakeCommand;

public class Robot {
    public Follower follower;
    public intakeCommand intakeCommand;
    public depositCommand depositCommand;
    public transferCommand transferCommand;

    public Robot(HardwareMap hardwareMap, Telemetry telemetry){
        this.intakeCommand = new intakeCommand(hardwareMap, telemetry);
        this.depositCommand = new depositCommand(hardwareMap, telemetry);
        this.transferCommand = new transferCommand(hardwareMap, telemetry);
        follower = Constants.create(hardwareMap);
    }
    public Command Follow(Path path){
        return follow(follower,path);
    }

    public Command periodic(){
        //return infinite(() -> depositCommand.periodic());
        return infinite(this::update);
    }

    public void setPose(Pose pose){
        follower.setPose(pose);
    }

    public void drive(double forward, double lateral, double turn){
        follower.manual(forward, lateral, turn);
    }

    public void update(){
        follower.update();
        intakeCommand.periodic();
        depositCommand.periodic();
    }

    public void startIntake(double power){
        intakeCommand.startIntake();
    }

    //    public void startShoot(){
//        flywheel.setPower(1);
//        transfer_motor_1.setPower(1);
//        transfer_motor_2.setPower(1);
//
}
