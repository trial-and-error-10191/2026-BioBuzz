package org.firstinspires.ftc.teamcode.Map;

import android.util.Pair;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagPoseFtc;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.HashMap;

abstract class MapBase {

    // Tag stuff
    HashMap<Integer, Pose3D> aprilTagMap = new HashMap<Integer, Pose3D>();
    AprilTagProcessor aprilTagProcessor = null;

    // my field position.
    Pose3D Position = new Pose3D(new Position(), new YawPitchRollAngles(AngleUnit.DEGREES,0,0,0,0));

    /**
     * set the initial pose on the field.
     * @param startingPose
     */
    public final void setStartingPose(Pose3D startingPose) {customSetStartingPose(startingPose);}
    abstract void customSetStartingPose(Pose3D startingPose);

    /**
     * add pairs of april tag ID to pose on the field.
     * @param AprilTagPosePairs all pairs of poses and tags to add this call.
     */
    @SafeVarargs
    public final void addAprilTagPoses(Pair<Integer, Pose3D>... AprilTagPosePairs) {
        for (Pair<Integer, Pose3D> tagPair : AprilTagPosePairs) {
            aprilTagMap.put(tagPair.first, tagPair.second);
        }
    }

    /**
     * Update current field pose based upon known pose of apriltag versus the observed pose.
     */
    private final boolean updateFromTags() {
        if (aprilTagProcessor.getDetections().isEmpty()) {
            return false;
        }

        boolean valid_april_tag_exists = false;
        for (AprilTagDetection det : aprilTagProcessor.getDetections()) {

            if (det instanceof AprilTagSingleDetection) {

                if (aprilTagMap.containsKey(((AprilTagSingleDetection) det).id)) {
                    valid_april_tag_exists = true;
                }
            }
        }
        return valid_april_tag_exists;
    }

    /**
     * Update the pose based upon motor movement
     */
    public final void update() {
        if (!updateFromTags()) {
         customUpdateFromMotors();
        }
    }
    abstract void customUpdateFromMotors();

    private static class Vector3 {
        float x;
        float y;
        float z;

        Vector3(float i) {
            x = i;
            y = i;
            z = i;
        }
        Vector3(float x, float y, float z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        public Vector3 subtract(Vector3 subtracting_vector) {
            return new Vector3(x - subtracting_vector.x, y - subtracting_vector.y, z - subtracting_vector.z);
        }
        public Vector3 mul(Vector3 multiplyingVector) {
            return new Vector3(x * multiplyingVector.x, y * multiplyingVector.y, z * multiplyingVector.z);
        }
    }
}
