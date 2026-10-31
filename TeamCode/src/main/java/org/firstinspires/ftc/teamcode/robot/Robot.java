package org.firstinspires.ftc.teamcode.robot;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.commands.depositCommand;
import org.firstinspires.ftc.teamcode.commands.transferCommand;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.intakeMechanism;
import org.firstinspires.ftc.teamcode.commands.intakeCommand;

public class Robot {
    public HardwareMap hardwaremap;
    public Follower follower;

    public Telemetry telemetry;


    intakeCommand intakeCommand;

    DcMotorEx intake;
    DcMotorEx flywheel;
    DcMotorEx transfer_motor_1;
    DcMotorEx transfer_motor_2;



    depositCommand depositCommand;
    transferCommand transferCommand;


    public Robot(HardwareMap hardwareMap){
        //hardwaremap = opmode.hardwareMap;
        //telemetry = opmode.telemetry;
        this.intakeCommand = new intakeCommand(hardwaremap, telemetry);
        this.depositCommand = new depositCommand(hardwaremap, telemetry);
        this.transferCommand = new transferCommand(hardwaremap, telemetry);
        follower = Constants.create(hardwareMap);
         intake = hardwareMap.get(DcMotorEx.class, "intake");
        transfer_motor_1 = hardwareMap.get(DcMotorEx.class, "transferMotor1");
        transfer_motor_2 = hardwareMap.get(DcMotorEx.class, "transferMotor2");
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
    }
    public Command Follow(Path path){
        return follow(follower,path);

    }
    public Command periodic(){
        //return infinite(() -> depositCommand.periodic());
        return infinite(() -> follower.update());
    }
    public void setPose(Pose pose){
        follower.setPose(pose);
    }

    public void drive(double forward, double lateral, double turn){
        follower.manual(forward, lateral, turn);
    }

    public void update(){
        follower.update();
    }

    public void startIntake(double power){

        intake.setPower(power);
    }
    public void startShoot(){

        flywheel.setPower(1);
        transfer_motor_1.setPower(1);
        transfer_motor_2.setPower(1);


    }


    public void stopIntake() {
        intake.setPower(0);
    }
}
