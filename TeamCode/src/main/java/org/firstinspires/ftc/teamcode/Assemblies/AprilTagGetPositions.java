package org.firstinspires.ftc.teamcode.Assemblies;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.List;

public class AprilTagGetPositions {
    Telemetry telemetry;
    double distGet;
    double bearingGet;
    public AprilTagGetPositions(AprilTagProcessor aprilTag, Telemetry telemetry) {
        aprilTag = new AprilTagProcessor.Builder()
                .setTagFamily(AprilTagProcessor.TagFamily.TAG_36h11)
                .build();

        // Lets the camera see the obelisk April Tag from far away, as we only need to see that one once.
        aprilTag.setDecimation(1);
        this.telemetry = telemetry;
    }
    public double findDist(AprilTagProcessor aprilTag, char desiredChar) {
        distGet = 0;
        List<AprilTagDetection> currentDetections = aprilTag.getDetections();
        singleTagDetect(currentDetections, desiredChar);
        clusterTagDetect(currentDetections, desiredChar);
        return distGet;
    }
    public double findBearing(AprilTagProcessor aprilTag, char desiredChar) {
        bearingGet = 0;
        List<AprilTagDetection> currentDetections = aprilTag.getDetections();
        singleTagDetect(currentDetections, desiredChar);
        clusterTagDetect(currentDetections, desiredChar);
        return bearingGet;
    }
    private int aprilTagSingleFilter(AprilTagSingleDetection singleDet, char desiredChar) {
        int killSwitch = 0;
        if (singleDet.metadata.name.charAt(0) != desiredChar) { // Makes the robot only look for desired April tags
            killSwitch = 1;
        }
        if (Math.abs(singleDet.ftcPose.roll) < 90) {
            killSwitch = 1;
        }
        return killSwitch;
    }
    private void singleTagDetect(List<AprilTagDetection> currentDetections, char desiredChar) {
        for (AprilTagDetection detection : currentDetections) {
            if (detection instanceof AprilTagSingleDetection) {
                AprilTagSingleDetection singleDet = (AprilTagSingleDetection) detection;
                if (aprilTagSingleFilter(singleDet, desiredChar) == 1) {
                    continue;
                }
                if (singleDet.metadata != null) {
                    distGet = singleDet.ftcPose.range;
                    bearingGet = singleDet.ftcPose.bearing;
                }
            }
        }
    }
    private int aprilTagClusterFilter(AprilTagClusterDetection clusterDet, char desiredChar) {
        int killSwitch = 0;
        if (clusterDet.metadata.name.charAt(0) != desiredChar) { // Makes the robot only look for desired clusters
            killSwitch = 1;
        }
        if (Math.abs(clusterDet.ftcPose.roll) < 90) {
            killSwitch = 1;
        }
        return killSwitch;
    }
    private void clusterTagDetect(List<AprilTagDetection> currentDetections, char desiredChar) {
        for (AprilTagDetection detection : currentDetections) {
            if (detection instanceof AprilTagClusterDetection) {
                AprilTagClusterDetection clusterDet = (AprilTagClusterDetection) detection;
                if (aprilTagClusterFilter(clusterDet, desiredChar) == 1) {
                    continue;
                }
                if (clusterDet.metadata != null) {
                    distGet = clusterDet.ftcPose.range;
                    bearingGet = clusterDet.ftcPose.bearing;
                }
                telemetry.addData("Cluster Amount", clusterDet.percentClusterFound);
                telemetry.addData("Cluster Range", clusterDet.ftcPose.range);
                telemetry.update();
            }
        }
    }
}
