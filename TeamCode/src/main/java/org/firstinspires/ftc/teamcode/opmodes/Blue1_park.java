package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class Blue1_park {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(80.9135, 9.9266, 90);
    private final Pose path1 = poseFactory.of(134.196, 34.2651, 180);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }


}
