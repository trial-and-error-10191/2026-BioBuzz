package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class MotorPower {
    DcMotor launchMotor = null;
    long start = System.nanoTime();
    public MotorPower(HardwareMap hwMap) {
        launchMotor = hwMap.get(DcMotor.class, "launchMotor");

        launchMotor.setDirection(DcMotor.Direction.REVERSE);
        launchMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        launchMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        launchMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void motorPowSetFaster(boolean button) {
        if (button && launchMotor.getPower() < 1 && System.nanoTime() - start >= 2E8) {
            start = System.nanoTime();
            launchMotor.setPower(launchMotor.getPower() + 0.05);
        }
    }
    public void motorPowSetSlow(boolean button) {
        if (button && launchMotor.getPower() > 0 && System.nanoTime() - start >= 2E8) {
            start = System.nanoTime();
            launchMotor.setPower(launchMotor.getPower() - 0.05);
        }
    }
    public void motorSetPower(boolean button) {
        if (button) {
            launchMotor.setPower(0.5);
        }
    }
    public void motorStop(boolean button) {
        if (button) {
            launchMotor.setPower(0);
        }
    }
}
