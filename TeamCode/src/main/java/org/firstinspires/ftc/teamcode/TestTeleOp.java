package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name="Test TeleOp")
public class TestTeleOp extends LinearOpMode {
    Robot robot = null;

    @Override
    public void runOpMode() {
        robot = new Robot(hardwareMap, telemetry);

        waitForStart();

        while(opModeIsActive()) {
            robot.update(gamepad1, gamepad2);
        }
    }
}
