package org.firstinspires.ftc.teamcode.visions;

import dev.nextftc.control.geometry.Pose2d;
import dev.nextftc.hardware.webcams.NextLimelight;
import dev.nextftc.units.Units;
import dev.nextftc.units.measuretypes.Distance;
import dev.nextftc.units.unittypes.DistanceUnit;

public class NextLimelightExample{
    NextLimelight limelight;
    public NextLimelightExample(){
        limelight = new NextLimelight("limelight");
    }
    public void startReading(int pipeline, int hz){
         limelight.startReading(pipeline, hz);
    }
    public Distance getDistance(DistanceUnit units, int id){
        Distance distance = limelight.getDistance(units,id);
        if (distance != null){
          return(distance);
        }else{
            return null;
        }
    }
    public Pose2d getPose(){
        Pose2d pose = limelight.getPose();
        if (pose != null){
            return(pose);
            }else{
                return null;
        }
    }

    public Pose2d getPedroPose(){
        Pose2d pose = limelight.getPedroPose();
        if (pose != null){
            return(pose);
        }else{
            return null;
        }
    }
}