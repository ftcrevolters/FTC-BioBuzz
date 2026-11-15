package org.firstinspires.ftc.teamcode.opmodes;

public class ShooterCalculator {

    // Alliance list enum
    public enum Alliance {
        RED, BLUE
    }

    // Returns target scoring coordinates based on your alliance
    public static double[] getTargetCoordinates(Alliance alliance) {
        if (alliance == Alliance.RED) {
            return new double[] { 72.0, 62.60 }; // Red target point
        } else {
            return new double[] { 72.0, 81.40 }; // Blue target point
        }
    }

    // Linear interpolation calibration table for flywheel velocity
    public static double calculateFlywheelVelocity(double distance) {
        double[][] calibrationTable = {
                {30.0, 1400.0},
                {60.0, 1800.0},
                {90.0, 2300.0},
                {120.0, 2800.0}
        };

        for (int i = 0; i < calibrationTable.length - 1; i++) {
            if (distance >= calibrationTable[i][0] && distance <= calibrationTable[i + 1][0]) {
                double d0 = calibrationTable[i][0];
                double v0 = calibrationTable[i][1];
                double d1 = calibrationTable[i + 1][0];
                double v1 = calibrationTable[i + 1][1];
                return v0 + (v1 - v0) * (distance - d0) / (d1 - d0);
            }
        }
        return distance < calibrationTable[0][0] ? calibrationTable[0][1] : calibrationTable[calibrationTable.length - 1][1];
    }
}