package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class PollenCollector {
    public enum CollectionState {
        EXTENDING,
        EXTENDED,
        RETRACTING,
        RETRACTED
    }
    CRServo pollenArm = null;
    CollectionState collectionState = null;
    Telemetry telemetry = null;
    ElapsedTime timer = null;

    // Time, in seconds, for the pollen arm to fully extend/retract
    private final float MOVEMENT_TIME = 2.0f;
    // Power for servo to extend/retract
    private final float MOVEMENT_POWER = 0.5f;

    public PollenCollector(HardwareMap hwMap, Telemetry telemetry) {
        this.telemetry = telemetry;
        pollenArm = hwMap.get(CRServo.class, "pollen_arm");
        collectionState = CollectionState.RETRACTED;    
        timer = new ElapsedTime();
        timer.reset();
    }

    public void update(Gamepad gp1, Gamepad gp2) {
        // Press Right Bumper to start extending arm
        if (gp1.rightBumperWasPressed() && collectionState == CollectionState.RETRACTED) {
            collectionState = CollectionState.EXTENDING;
            timer.reset();
        }
        // Press Left Bumper to start retracting arm
        if (gp1.leftBumperWasPressed() && collectionState == CollectionState.EXTENDED) {
            collectionState = CollectionState.RETRACTING;
            timer.reset();
        }

        if (collectionState == CollectionState.EXTENDING) {
            // Extend for the specified time at the specified power, then stop
            if (timer.seconds() < MOVEMENT_TIME) {
                pollenArm.setPower(MOVEMENT_POWER);
            } else {
                pollenArm.setPower(0.0);
                collectionState = CollectionState.EXTENDED;
            }
        } else if (collectionState == CollectionState.RETRACTING) {
            if (timer.seconds() < MOVEMENT_TIME) {
                pollenArm.setPower(-MOVEMENT_POWER);
            } else {
                pollenArm.setPower(0.0);
                collectionState = CollectionState.RETRACTED;
            }
        }
    }
}
