package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;


import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

    public class Blue1Auton_pt2 {

        private final PoseFactory poseFactory = PoseFactory.degrees();

        private final Pose start = poseFactory.of(82.1716, 129.3451, 270);
        private final Pose path1 = poseFactory.of(83.2248, 107.1675, 270);
        private final Pose point2Start = poseFactory.of(83.2248, 107.1675, 0);
        private final Pose point2 = poseFactory.of(120.9566, 127.6459, 0);
        private final Pose point2Control1 = poseFactory.of(119.5565, 100.5109, 0);
        private final Pose point3Start = poseFactory.of(120.9566, 127.6459, 0);
        private final Pose point3 = poseFactory.of(85.4535, 28.6583, 90);
        private final Pose point3Control1 = poseFactory.of(132.5491, 42.278, 0);
        private final Pose point4Start = poseFactory.of(85.4535, 28.6583, 0);
        private final Pose point4 = poseFactory.of(95.0275, 20.1962, 270);
        private final Pose point5Start = poseFactory.of(95.0275, 20.1962, 0);
        private final Pose point5 = poseFactory.of(84.4061, 31.5328, 90);
        private final Pose point6 = poseFactory.of(134.1804, 34.7306, -176.324);

        public Path path1() {
            return Paths.line(start, path1).linear(start, path1);
        }

        public Path path2() {
            return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
        }

        public Path path3() {
            return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
        }

        public Path path4() {
            return Paths.line(point4Start, point4).linear(point4Start, point4);
        }

        public Path path5() {
            return Paths.line(point5Start, point5).linear(point5Start, point5);
        }

        public Path path6() {
            return Paths.line(point5, point6).reverseTangent();
        }
    }


