package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;



import org.firstinspires.ftc.teamcode.robot.Robot;

@TeleOp (name="Test Teleop", group = "reVolter-Teleop")
public class teliop extends OpMode {
    //private Follower follower;

    private Robot robot;
    double depositVelocity = 1590;
    Pose current = null;
    double heading;

    final double  RANGE_MIN = 30.0;
    final double RANGE_MAX = 48.0;
    final double MOTOR_MIN_VEL = 1450;
    final double MOTOR_MAX_VEL = 1590;
    double hiveX = 84;
    double hiveY = 84;
//    Limelight3A limelight;


    @Override
    public void init() {
        robot = new Robot(hardwareMap, telemetry);
        if (PoseStorage.isValid()) {
            robot.follower.setPose(PoseStorage.currentPose);
            telemetry.addLine("Autonomous pose restored");
        } else {
            robot.setPose(82, 132, 270);
            telemetry.addLine("WARNING: No saved pose");
        }
//        limelight = hardwareMap.get(Limelight3A.class, "limelight");
//        limelight.setPollRateHz(100); // This sets how often we ask Limelight for data (100 times per second)
        Scheduler.reset();
    }

    @Override
    public void start() {
        //robot.depositCommand.startDeposit(depositVelocity).schedule();
        //limelight.start(); // makes limelight start looking
    }

    public double getVelocity(){
        double dx = hiveX - current.x();
        double dy = hiveY - current.y();
        heading = Math.toDegrees(Math.atan2(dy, dx));
        double robotDistance = Math.hypot(dx, dy);

        // How map function Works
        //• Normalize: Subtract range_min from distance and divide by the range span
        //              (range_max - range_min) to find where distance sits.
        //• Scale:     Multiply that by the target span motor_max - motor_min.
        //• Offset:    Add motor_min to shift the result into the new starting bound.
        double normalize = (robotDistance-RANGE_MIN)/(RANGE_MAX-RANGE_MIN);
        double scale =  normalize*(MOTOR_MAX_VEL-MOTOR_MIN_VEL);
        double motorVelocity = MOTOR_MIN_VEL + scale;

        motorVelocity = Math.min(motorVelocity, 1590);

        telemetry.addData("Distance", robotDistance);
        telemetry.addData("Velocity", motorVelocity);
        telemetry.addData("Target heading", heading);
        return motorVelocity;
    }
//    public void setAlliance(int alliance){
//        if (alliance == 1){
//            limelight.pipelineSwitch(1);
//        }
//        if (alliance == 0){
//            limelight.pipelineSwitch(0);
//        }
//    }
    @Override
    public void loop() {
        Scheduler.execute();
        //LLResult result = limelight.getLatestResult();
        current = robot.follower.pose();
        hiveY = current.y()>72? 84:60;
        // Shoot
//        if (gamepad1.dpad_left){
//            setAlliance(1); // red
//        }
//        if(gamepad1.dpad_right){
//            setAlliance(0); // blue
//        }
        if (gamepad1.right_trigger > 0.1) {
            robot.depositCommand.startDeposit(1500).schedule();
        }
        if (gamepad1.left_trigger > 0.1) {
            robot.depositCommand.startDeposit(0).schedule();
        }

        // Transfer and intake
        if (gamepad1.a) {
            robot.transferCommand.startTransfer().schedule();
            robot.intakeCommand.startIntake(0.7).schedule();
        }
        if (gamepad1.b) {
            robot.transferCommand.stopTransfer().schedule();
            robot.intakeCommand.stopIntake().schedule();
        }
        if (gamepad1.x) {
            robot.transferCommand.reverseTransfer().schedule();
            robot.intakeCommand.spitIntake().schedule();
        }

        // Gate
        if (gamepad1.right_bumper) {
            robot.transferCommand.unblock().schedule();
        }
        if (gamepad1.left_bumper) {
            robot.transferCommand.block().schedule();
        }

        // flower
        if (gamepad1.dpad_down) {
            robot.intakeCommand.TakeFlower().schedule();
        }
        if (gamepad1.dpad_up) {
            robot.intakeCommand.RaiseFlower().schedule();
        }
        if (gamepad1.y) {
                robot.transferCommand.stopTransfer().schedule();
                robot.intakeCommand.stopIntake().schedule();
                robot.transferCommand.unblock().schedule();
                robot.follower.hold(robot.poseFactory.of(current.x(), current.y(), heading));
                robot.follower.update();
                // ToDo fix the 2 sec delay to smart way if waiting
                waitMs(2000);
                robot.depositCommand.startDeposit(getVelocity()).schedule();
                robot.transferCommand.startTransfer().schedule();
                robot.intakeCommand.startIntake(0.7).schedule();
                waitMs(2000);
//            if(result == null || !result.isValid()){
//                telemetry.addData("hive status","tipped");
//            }
//            robot.transferCommand.stopTransfer().schedule();
//            robot.intakeCommand.stopIntake().schedule();
//            robot.transferCommand.unblock().schedule();
//            robot.follower.hold(robot.poseFactory.of(current.x(), current.y(), heading));
//            robot.follower.update();
           // ToDo fix the 2 sec delay to smart way if waiting
//            robot.transferCommand.stopTransfer().schedule();
//            robot.intakeCommand.stopIntake().schedule();
//            robot.transferCommand.unblock().schedule();
//            waitMs(2000);
//            robot.depositCommand.startDeposit(getVelocity()).schedule();
//            robot.transferCommand.startTransfer().schedule();
//            robot.intakeCommand.startIntake(0.7).schedule();
//            waitMs(2000);
        }

        robot.follower.manual(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);
        robot.follower.update();

        telemetry.addData("Pose", "x=%.1f y=%.1f h=%.1f",
                current.x(), current.y(), Math.toDegrees(current.heading()));

//        if (result != null && result.isValid()) {
//            telemetry.addData("hive status","not tipped");
//        }
//        if(result == null || !result.isValid()){
//            if(result == null){telemetry.addData("Limelight", "No Targets");}
//
//        }

        robot.follower.update();
        robot.update();
        telemetry.update();
    }
}
