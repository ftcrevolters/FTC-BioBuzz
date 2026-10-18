package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.Robot_Opmode;
@TeleOp
public class teliop extends Robot_Opmode {
    @Override
    public  void init() {
        super.init();
    }
    @Override
    public void start(){
        //robot.intake.on().schedule();
    }
    @Override
    public void loop(){
        if(gamepad1.a){
            //robot.intake.on().schedule();
        }
        if(gamepad1.b){
            //robot.intake.off().schedule();
        }
        super.loop();
        }
    }
