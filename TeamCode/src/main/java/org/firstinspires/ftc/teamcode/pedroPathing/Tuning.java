package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.tuning.autotune.Procedure;

import org.firstinspires.ftc.teamcode.pedroPathing.Procedures.MecanumTuner;

public class Tuning {
    public static Procedure mecanumTuner() {
        return new MecanumTuner();
    }
    // Tuners go here
}
