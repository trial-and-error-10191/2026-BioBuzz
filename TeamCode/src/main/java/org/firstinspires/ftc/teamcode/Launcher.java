package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Launcher {
    public enum LaunchState {
        OFF,
        LAUNCHING
    }
    LaunchState launchState = null;
    DcMotor launchMotor = null;
    Servo pollenGuard = null;
    Telemetry telemetry = null;
    ElapsedTime timer = null;

    // Servo position that allows pollen/nectar through
    private final float OPEN_POSITION = 1.0f;
    // Servo position that blocks pollen/nectar from passing through
    private final float BLOCK_POSITION = 0.0f;
    // Time it takes for launch motor to actual get up to launching speed
    private final float LAUNCH_RAMPUP_TIME = 2.0f;
    // Power needed for launch motors to successfully launch pollen/nectar
    private final float LAUNCH_SPEED = 0.55f;

    public Launcher(HardwareMap hwMap, Telemetry telemetry) {
        this.telemetry = telemetry;
        launchMotor = hwMap.get(DcMotor.class, "launch_motor");
        launchMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        pollenGuard = hwMap.get(Servo.class, "pollen_guard");
        timer = new ElapsedTime();
        timer.reset();
        launchState = LaunchState.OFF;
    }

    public void update(Gamepad gp1, Gamepad gp2) {
        if (gp1.aWasPressed()) {
            switch(launchState){
                case OFF:
                    launchState = LaunchState.LAUNCHING;
                    startLaunching();
                    break;
                case LAUNCHING:
                    launchState = LaunchState.OFF;
                    stopLaunching();
                    break;
                default:
                    telemetry.addData("Invalid Launch State:", launchState);
            }
        }

        if (launchState == LaunchState.LAUNCHING) {
            if (timer.seconds() > LAUNCH_RAMPUP_TIME) {
                pollenGuard.setPosition(OPEN_POSITION);
            }
        }
    }

    private void startLaunching() {
        timer.reset();
        launchMotor.setPower(LAUNCH_SPEED);
    }

    private void stopLaunching() {
        pollenGuard.setPosition(BLOCK_POSITION);
        launchMotor.setPower(0.0);
    }
}
