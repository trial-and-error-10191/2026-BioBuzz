package org.firstinspires.ftc.teamcode.Map;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import java.util.HashMap;

public class MecanumMap extends MapBase{

    // wheel maps
    HashMap<DcMotor, Float> wheelRadiusMap = new HashMap<>();
    HashMap<DcMotor, Float> wheelEcPerRotationMap = new HashMap<>();

    /**
     * assign initial motors by name
     */
    MecanumMap() {

    }

    @Override
    void customSetStartingPose(Pose3D startingPose) {

    }

    @Override
    void customUpdateFromMotors() {
        this.Position;
    }
}
