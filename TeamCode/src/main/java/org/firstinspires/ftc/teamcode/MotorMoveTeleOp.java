package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp (name = "MoveMotor", group = "Test")
public class MotorMoveTeleOp extends LinearOpMode {
    @Override
    public void runOpMode() {
        MotorPower motorPower = new MotorPower(hardwareMap);
        waitForStart();
        while (opModeIsActive()) {
            motorPower.motorSetPower(gamepad1.a);
            motorPower.motorStop(gamepad1.b);
            motorPower.motorPowSetFaster(gamepad1.right_bumper);
            motorPower.motorPowSetSlow(gamepad1.left_bumper);

            telemetry.addData("Motor power", motorPower.launchMotor.getPower());
            telemetry.update();
        }
    }
}
