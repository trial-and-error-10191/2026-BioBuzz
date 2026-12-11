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

public abstract class MapBase {

    // Tag stuff
    HashMap<Integer, Pose3D> aprilTagMap = new HashMap<Integer, Pose3D>();
    AprilTagProcessor aprilTagProcessor = null;

    // robot specific stuff
    robotConfig basicMapConfig;

    MapBase(robotConfig robotConfig) {
        this.basicMapConfig = robotConfig;
    }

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
     * Update the pose.
     * If cannot update from tags, fall onto motor tracking.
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

        public Vector3 subtract(Vector3 subtractingVector) {
            return new Vector3(x - subtractingVector.x, y - subtractingVector.y, z - subtractingVector.z);
        }
        public Vector3 mul(Vector3 multiplyingVector) {
            return new Vector3(x * multiplyingVector.x, y * multiplyingVector.y, z * multiplyingVector.z);
        }
        public Vector3 add(Vector3 addingVector) {
            return new Vector3(x + addingVector.x, y + addingVector.y, z + addingVector.z);
        }
    }

    public static class robotConfig {

        Pose3D cameraPoseFromRobotCenter;
        Pose3D Position;

        /**
         * constructor for the configuration class.
         * @param cameraPoseFromRobotCenter the pose from what is considered the "center" of the robot. be sure to be consistent about the center.
         * @param startingPosition starting position of the robot on the field, MUST be in the same space as the apriltags.
         */
        public robotConfig(Pose3D cameraPoseFromRobotCenter, Pose3D startingPosition) {
            this.cameraPoseFromRobotCenter = cameraPoseFromRobotCenter;
            this.Position = startingPosition;
        }
    }
}
