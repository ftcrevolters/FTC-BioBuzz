package org.firstinspires.ftc.teamcode.opmodes;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class Blue2_park {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(84, 132, 90);
    private final Pose path1 = poseFactory.of(136.7153, 39.9235, 180);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }
}
