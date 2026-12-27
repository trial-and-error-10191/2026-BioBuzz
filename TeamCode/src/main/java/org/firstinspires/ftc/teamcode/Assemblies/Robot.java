package org.firstinspires.ftc.teamcode.Assemblies;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Robot {
    public AprilTagGetPositions aprilTagGetPos;
    public CameraDefinition camDef;
    public DriveTrain driveTrain;
    Telemetry telemetry;
    public Robot(HardwareMap hwMap, Telemetry telemetry) {
        camDef = new CameraDefinition(hwMap, telemetry);
//        aprilTagGetPos = new AprilTagGetPositions(camDef.aprilTag, telemetry);
        driveTrain = new DriveTrain(hwMap, telemetry);
        this.telemetry = telemetry;
    }
//    public void driveByAprilTags(char desiredChar) {
//        double tagDist = aprilTagGetPos.findDist(camDef.aprilTag, desiredChar);
//        double driveSpeed;
//        if (tagDist != 0 && (tagDist >= 70 || tagDist <= 55)) {
//            driveSpeed = -1.02 + 0.0157 * tagDist + 9.29E-37 * Math.pow(tagDist, 2);
//        } else {
//            driveSpeed = 0;
//        }
//        if (Math.abs(driveSpeed) < 0.1 && driveSpeed != 0) {
//            driveSpeed = 0.1;
//        }
//        driveTrain.drivePowerForward(driveSpeed, 0.1);
//        telemetry.addData("Drive Speed", driveSpeed);
//        telemetry.addData("Distance", tagDist);
//        telemetry.update();
//    }
//    public void turnByAprilTags(char desiredChar) {
//        if (aprilTagGetPos.findBearing(camDef.aprilTag, desiredChar) > 5) {
//            driveTrain.drivePowerTurn(-0.1, 0.1);
//        } else if (aprilTagGetPos.findBearing(camDef.aprilTag, desiredChar) < -5) {
//            driveTrain.drivePowerTurn(0.1, 0.1);
//        }
//    }
}
