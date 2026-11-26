package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;


import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;


public class Blue2Auton_pt2 {public class Paths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(81.7111, 10.1922, 90);
    private final Pose path1 = poseFactory.of(82.6024, 117.267, -90);
    private final Pose path1Control1 = poseFactory.of(58.0623, 71.1094, 0);
    private final Pose point2Start = poseFactory.of(82.6024, 117.267, 0);
    private final Pose point2 = poseFactory.of(124.1261, 138.8904, 0);
    private final Pose point3Start = poseFactory.of(124.1261, 138.8904, 0);
    private final Pose point3 = poseFactory.of(85.5082, 21.5427, 90);
    private final Pose point3Control1 = poseFactory.of(129.9781, 41.7939, 0);
    private final Pose point4Start = poseFactory.of(85.5082, 21.5427, 0);
    private final Pose point4 = poseFactory.of(92.1332, 5.9383, -90);
    private final Pose point5Start = poseFactory.of(92.1332, 5.9383, 0);
    private final Pose point5 = poseFactory.of(89.7419, 24.8532, 90);
    private final Pose point6 = poseFactory.of(137.9205, 32.1529, -171.3845);

    public Path path1() {
        return com.pedropathing.api.Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return com.pedropathing.api.Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return com.pedropathing.api.Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return com.pedropathing.api.Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return com.pedropathing.api.Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return com.pedropathing.api.Paths.line(point5, point6).reverseTangent();
    }

    }

}