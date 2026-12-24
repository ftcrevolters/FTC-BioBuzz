package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.math.Pose;

public final class PoseStorage {

    public static Pose currentPose = null;
    public static boolean isRed = false;

    public static boolean isValid() {
        return currentPose != null;
    }

    public static void save(Pose pose, boolean pisRed) {
        currentPose = new Pose(
                pose.x(),
                pose.y(),
                pose.heading()
        );
        isRed = pisRed;
    }

    public static void clear() {
        currentPose = null;
    }
}