package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.robot.Robot;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.robot.Robot;

public class Intake {
  DcMotor power;
  Mode mode= Mode.off;
          Telemetry telemetry;
                  double Power=1;
  double reverse = -1;
          double off = 0;
          public Intake(Robot robot){
              power = robot.Hmap.get(DcMotor.class, "power");
              this.telemetry=robot.Tmet;
          }
          public Command On(){
              return instant(()-> mode=Mode.on).requiring(power);
          }
          public Command off(){
              return instant(()-> mode=Mode.off).requiring(power);
          }
          public Command reverse(){
              return instant(()-> mode=Mode.reverse).requiring(power);
          }
          public Command periodic(){
              return infinite(()->{
                  switch(mode){
                      case on:
                          power.setPower(Power);
                          break;
                      case off:
                          power.setPower(off);
                          break;
                      case reverse:
                          power.setPower(reverse);
                          break;

                  }

                  telemetry.addData("Power", power.getPower());

              });
          }
  enum Mode{
        on,
        off,
        reverse
    }
}
