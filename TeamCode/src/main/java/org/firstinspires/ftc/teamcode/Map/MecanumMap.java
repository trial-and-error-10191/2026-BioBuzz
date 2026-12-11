package org.firstinspires.ftc.teamcode.Map;

import androidx.core.view.MotionEventCompat;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import java.util.HashMap;

public class MecanumMap extends MapBase{

    MecanumMapConfig config;

    /**
     * construct using both a robot config and a motor config.
     */
    public MecanumMap(MecanumMapConfig motorsConfig, robotConfig basicRobotConfig) {
        super(basicRobotConfig);
        config = motorsConfig;
    }

    @Override
    void customSetStartingPose(Pose3D startingPose) {

    }

    @Override
    void customUpdateFromMotors() {

    }

    public static class MecanumMapConfig {
        // wheel maps
        HashMap<DcMotor, Float> wheelRadiusMap = null;
        HashMap<DcMotor, Float> wheelEcPerRotationMap = null;

        /**
         * constructor for those who wish to make assign wheel parameters manually.
         */
        public MecanumMapConfig() {
            wheelRadiusMap = new HashMap<>();
            wheelEcPerRotationMap = new HashMap<>();
        }

        /**
         * a construction option for the most common configuration. that being same size wheels and identical motors.
         * @param sharedRadius wheel radius
         * @param sharedEc motors encoder counts per rotation (see manufacturers website)
         * @param motors all motors to be used.
         */
        public MecanumMapConfig(float sharedRadius, float sharedEc, DcMotor... motors) {
            this(); // make sure of proper initialization
            fillRadiiFromSingle(sharedRadius, motors);
            fillEcFromSingle(sharedEc, motors);
        }

        /**
         * Populates radius map for all listed DcMotors using one value.
         * @param sharedRadius the radius to be used for all motors provided.
         * @param motors all motors to assign shared radius to.
         */
        public void fillRadiiFromSingle(float sharedRadius, DcMotor... motors) {
            for (DcMotor motor : motors) {
                wheelRadiusMap.put(motor, sharedRadius);
            }
        }

        /**
         * Populates encoder counts per rotation map for all listed DcMotors using one value.
         * @param sharedEc the encoder counts per rotation to be used for all motors provided.
         * @param motors all motors to assign encoder counts per rotation to.
         */
        public void fillEcFromSingle(float sharedEc, DcMotor... motors) {
            for (DcMotor motor : motors) {
                wheelEcPerRotationMap.put(motor, sharedEc);
            }
        }
    }

}
