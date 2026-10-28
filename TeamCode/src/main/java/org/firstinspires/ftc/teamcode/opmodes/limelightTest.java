package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.sensors.GameElementDetector;

public class limelightTest extends LinearOpMode {
    GameElementDetector x;

    @Override
    public void runOpMode() throws InterruptedException {
        while(opModeInInit()){

        }

        waitForStart();

        while(!isStopRequested()){
            x.start();
            x.allianceNectar(GameElementDetector.Alliance.RED);
            x.allianceNectar(GameElementDetector.Alliance.BLUE);
            x.setTarget(GameElementDetector.Target.POLLEN);
            x.setTarget(GameElementDetector.Target.BLUE_NECTAR);
            x.setTarget(GameElementDetector.Target.RED_NECTAR);
        }
    }
}
