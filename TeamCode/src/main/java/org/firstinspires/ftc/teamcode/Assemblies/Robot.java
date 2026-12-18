package org.firstinspires.ftc.teamcode.Assemblies;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Robot {
    public AprilTagGetPositions aprilTagGetPos;
    public CameraDefinition camDef;
    public DriveTrain driveTrain;
    Telemetry telemetry;
    public Robot(HardwareMap hwMap, Telemetry telemetry) {
        camDef = new CameraDefinition(hwMap);
        aprilTagGetPos = new AprilTagGetPositions(camDef.aprilTag, telemetry);
        driveTrain = new DriveTrain(hwMap, telemetry);
        this.telemetry = telemetry;
    }
    public void driveByAprilTags(char desiredChar) {
        if (aprilTagGetPos.findDist(camDef.aprilTag, desiredChar) >= 30) {
            driveTrain.drivePowerForward(1, 0.3);
        } else if (aprilTagGetPos.findDist(camDef.aprilTag, desiredChar) <= 20) {
            driveTrain.drivePowerForward(-1, 0.3);
        }
    }
    public void turnByAprilTags(char desiredChar) {
        if (aprilTagGetPos.findBearing(camDef.aprilTag, desiredChar) > 5) {
            driveTrain.drivePowerTurn(-0.1, 0.1);
        } else if (aprilTagGetPos.findBearing(camDef.aprilTag, desiredChar) < -5) {
            driveTrain.drivePowerTurn(0.1, 0.1);
        }
    }
}
