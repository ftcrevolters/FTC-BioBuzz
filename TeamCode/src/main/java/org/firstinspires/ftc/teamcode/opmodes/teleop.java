package org.firstinspires.ftc.teamcode.opmodes;


import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.robotOpMode;

@TeleOp(name="TeleOp")
public class teleop extends robotOpMode {
    @Override
    public void init(){super.init();}
    @Override
    public void start(){
        robot.intake.On().schedule();
    }
    @Override
    public void loop(){
        if(gamepad1.a){
            robot.intake.On().schedule();
        }
        if(gamepad1.b){
            robot.intake.off().schedule();
        }
        super.loop();
    }
}
