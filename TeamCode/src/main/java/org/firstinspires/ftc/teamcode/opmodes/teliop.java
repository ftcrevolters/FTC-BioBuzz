package org.firstinspires.ftc.teamcode.opmodes;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.robot.Robot;
@TeleOp (name="Test Teleop", group = "reVolter-Teleop")
public class teliop extends OpMode {
    //private Follower follower;

    private Robot robot;

    @Override
    public void init() {
        robot = new Robot(hardwareMap,telemetry);
    }

    public void start() {
        //robot.intake.on().schedule();

    }

    public void loop() {
        Scheduler.execute();

        double power = gamepad1.left_trigger;

        if (gamepad1.dpad_up) {
            robot.intakeCommand.startIntake().schedule();
        }
        if (gamepad1.dpad_left) {
            robot.intakeCommand.stopIntake().schedule();
        }

        if (gamepad1.dpad_down) {
            robot.intakeCommand.spitIntake().schedule();
        }

       // if (gamepad1.a) {
            //robot.depositCommand.startDeposit().schedule();
        //}

        //if (gamepad1.b) {
           // robot.transferCommand.startShoot().schedule();
        //}

        //if (gamepad1.x) {
           // robot.depositCommand.endShoot().schedule();
            //robot.transferCommand.endShoot().schedule();
        //}

        //if (gamepad1.left_trigger_pressed) {
            //robot.intake.on().schedule();
            //robot.deposit.on().schedule();
            //robot.transfer.on().schedule
           // robot.depositCommand.startShoot().schedule();
       // }
        robot.drive(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);
        robot.update();
    }
}