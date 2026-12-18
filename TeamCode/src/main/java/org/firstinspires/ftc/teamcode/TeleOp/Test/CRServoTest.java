package org.firstinspires.ftc.teamcode.TeleOp.Test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;

@TeleOp (name = "CRServo Test", group = "org/firstinspires/ftc/teamcode/TeleOp/Test")
public class CRServoTest extends LinearOpMode {
    CRServo pollenPusher = null;

    long pollenPushTimer = System.nanoTime();
    public void runOpMode() {
        pollenPusher = hardwareMap.get(CRServo.class, "pollen_pusher");
        int xPressCounter = 0;
        pollenPusher.setPower(0);
        waitForStart();
        while (opModeIsActive()) {
            if(gamepad1.xWasPressed()){
                xPressCounter++;
            }
            if (pollenPusher.getPower() != 1 && xPressCounter%2 == 1) {
                if (Math.abs(pollenPushTimer - System.nanoTime()) <= 2E9) {
                    telemetry.addData("A", "");
                    pollenPusher.setPower(-1);
                } else {
                    telemetry.addData("B", "");
                    pollenPusher.setPower(0);
                }
            } else if (pollenPusher.getPower() != -1 && xPressCounter%2 == 0 && xPressCounter != 0) {
                if (Math.abs(pollenPushTimer - System.nanoTime()) <= 2E9) {
                    telemetry.addData("C", "");
                    pollenPusher.setPower(1);
                } else {
                    telemetry.addData("D", "");
                    pollenPusher.setPower(0);
                }
            }
            if (pollenPusher.getPower() == 0 && gamepad1.x) {
                pollenPushTimer = System.nanoTime();
            }
            telemetry.addData("Servo power", pollenPusher.getPower());
            telemetry.addData("Timer", (pollenPushTimer - System.nanoTime()) / 1E9);
            telemetry.update();
        }
    }
}
