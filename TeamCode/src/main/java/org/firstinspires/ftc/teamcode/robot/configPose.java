package org.firstinspires.ftc.teamcode.robot;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class configPose {

    /*
      BLUE Side
    */
    // Poses
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose BLUE_FAR_START = poseFactory.of(82, 132, 270);
    private final Pose BLUE_NEAR_START = poseFactory.of(84, 12, 90);
    private final Pose BLUE_FAR_SHOOT = poseFactory.of(82, 116, 270);
    private final Pose BLUE_NEAR_SHOOT = poseFactory.of(82, 25, 90);
    private final Pose BLUE_NEAR_FLOWER = poseFactory.of(96, 18, 270);
    private final Pose BLUE_FAR_FLOWER = poseFactory.of(12, 24, 90);
    private final Pose BLUE_INSIDE_CONTROL = poseFactory.of(65, 78, 0);
    private final Pose BLUE_PARK = poseFactory.of(130, 25, 90);
    private final Pose BLUE_GARDEN = poseFactory.of(120, 132, 0);

    private final Robot robot;
    public configPose(Robot robot) {
        this.robot = robot;
    }

    public Path blueToFarShoot() {
        return Paths.line(BLUE_FAR_START, BLUE_FAR_SHOOT).linear(BLUE_FAR_START, BLUE_FAR_SHOOT);
    }

    public Path blueToNearFlower() {
        return Paths.curve(BLUE_FAR_SHOOT, BLUE_INSIDE_CONTROL, BLUE_NEAR_FLOWER).linear(BLUE_FAR_SHOOT, BLUE_NEAR_FLOWER);
    }

    public Path blueToNearShoot() {
        return Paths.line(BLUE_NEAR_FLOWER, BLUE_NEAR_SHOOT).constant(BLUE_NEAR_FLOWER);
    }

    public Path blueToPark() {
        return Paths.line(BLUE_NEAR_SHOOT, BLUE_PARK).constant(BLUE_PARK);
    }

    /*
       RED Side
     */
    private final Pose RED_NEAR_START = poseFactory.of(60, 10, 90);
    private final Pose RED_FAR_START = poseFactory.of(60, 10, 90);
    private final Pose RED_NEAR_SHOOT = poseFactory.of(60, 25, 90);
    private final Pose RED_FAR_SHOOT = poseFactory.of(60, 116, 270);

    private final Pose RED_NEAR_FLOWER = poseFactory.of(48, 132, 90);
    private final Pose RED_FAR_FLOWER = poseFactory.of(12, 24, 90);
    private final Pose RED_PARK = poseFactory.of(11, 120, 270);
    private final Pose RED_INSIDE_CONTROL = poseFactory.of(65, 78, 0);
    private final Pose RED_GARDEN = poseFactory.of(24, 12, 0);


    public Path redToNearShoot() {
        return Paths.line(RED_NEAR_START, RED_NEAR_SHOOT).constant(RED_NEAR_SHOOT);
    }

    public Path redToFarFlower() {
        return Paths.curve(RED_NEAR_SHOOT, RED_INSIDE_CONTROL, RED_NEAR_FLOWER).linear(RED_NEAR_START, RED_NEAR_FLOWER);
    }
    public Path redToFarShoot() {
        return Paths.line(RED_NEAR_FLOWER, RED_FAR_SHOOT).linear(RED_NEAR_FLOWER, RED_FAR_SHOOT);
    }

    public Path redToPark() {
        return Paths.line(RED_FAR_SHOOT, RED_PARK).constant(RED_PARK);
    }


    private Command blueAutoRoutineFar() {
        return sequential(
                // Start flywheel
                parallel(
                        robot.depositCommand.startDeposit(1510),
                        robot.Follow(blueToFarShoot())
                ),

                waitMs(1000),

                // Start shooting at far end
                robot.transferCommand.unblock(),
                waitMs(2000),

                parallel(
                        robot.intakeCommand.startIntake(0.7),
                        robot.transferCommand.startTransfer()
                ),
                waitMs(3000),

                // Go to flower near end
                parallel(
                        robot.Follow(blueToNearFlower()),
                        robot.intakeCommand.stopIntake(),
                        robot.transferCommand.stopTransfer(),
                        robot.transferCommand.block(),
                        robot.intakeCommand.TakeFlower()
                ),

                // Start flower intake
                parallel(
                        robot.intakeCommand.startIntake(0.7),
                        robot.transferCommand.startTransfer()
                ),
                waitMs(4000),

//              // rotate back and shoot
                parallel(
                        robot.intakeCommand.stopIntake(),
                        robot.transferCommand.stopTransfer()
                ),

                robot.Follow(blueToNearShoot()),
                robot.transferCommand.unblock(),
                waitMs(1000),
                parallel(
                        robot.intakeCommand.startIntake(0.7),
                        robot.transferCommand.startTransfer()
                ),
//              // Go to Park
                waitMs(2000),
                robot.Follow(blueToPark())
        );
    }
}


