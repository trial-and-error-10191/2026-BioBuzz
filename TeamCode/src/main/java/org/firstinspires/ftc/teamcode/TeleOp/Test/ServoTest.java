package org.firstinspires.ftc.teamcode.TeleOp.Test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp (name = "Pollen Blocker Test", group = "org/firstinspires/ftc/teamcode/TeleOp/Test")
public class ServoTest extends LinearOpMode {
    long start = System.nanoTime();
    Servo pollenBlocker = null;
    public void runOpMode() {
        pollenBlocker = hardwareMap.get(Servo.class, "pollen_blocker");
        waitForStart();
        while (opModeIsActive()) {
            if (gamepad1.x && pollenBlocker.getPosition() != 1.0) {
                if (System.nanoTime() - start >= 5E8) {
                    pollenBlocker.setPosition(pollenBlocker.getPosition() + 0.1);
                    start = System.nanoTime();
                }
            }
            if (gamepad1.b && pollenBlocker.getPosition() != 0) {
                if (System.nanoTime() - start >= 5E8) {
                    pollenBlocker.setPosition(pollenBlocker.getPosition() - 0.1);
                    start = System.nanoTime();
                }
            }
            telemetry.addData("Current Blocker Position", pollenBlocker.getPosition());
            telemetry.update();
        }
    }
}