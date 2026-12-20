package org.firstinspires.ftc.teamcode.opmodes;

public class ShooterCalculator {

    // All 4 Hive options
    public static double hiveX;
    public static double hiveY;

    public static double xdis;
    public static double ydis;
    public enum HiveTarget {
        HIVE_1, // (47.27, 62.60)
        HIVE_2, // (47.27, 81.40)
        HIVE_3, // (96.73, 62.60)
        HIVE_4  // (96.73, 81.40)
    }

    public static double[] getTargetCoordinates(HiveTarget hive) {
        switch (hive) {
            case HIVE_1:
                hiveX = 47.27;
                hiveY = 62.60;
                return new double[] { 47.27, 62.60 };
            case HIVE_2:
                hiveX = 47.27;
                hiveY = 81.40;
                return new double[] { 47.27, 81.40 };
            case HIVE_3:
                hiveX = 96.73;
                hiveY = 62.60;
                return new double[] { 96.73, 62.60 };
            case HIVE_4:
                hiveX = 96.73;
                hiveY = 81.40;
                return new double[] { 96.73, 81.40 };
            default:
                hiveX = 47.27;
                hiveY = 62.60;
                return new double[] { 47.27, 62.60 };
        }
    }

    public static double shootAngle(double x, double y){
        xdis = hiveX - x;
        ydis = hiveY = y;
        return Math.atan(xdis/ydis);
    }
    public static double hiveDistance(){
        return Math.sqrt(xdis*xdis + ydis*ydis);
    }
    // Linear interpolation calibration table for flywheel velocity
    public static double calculateFlywheelVelocity() {
        double distance = hiveDistance();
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