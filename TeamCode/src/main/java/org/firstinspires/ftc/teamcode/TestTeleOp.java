package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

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
