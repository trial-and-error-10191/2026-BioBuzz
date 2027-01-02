package org.firstinspires.ftc.teamcode.TeleOp.Test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Assemblies.DriveTrain;

@TeleOp(name = "Drive Testing", group = "Test")
public class DriveTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        DriveTrain driveTrain = new DriveTrain(hardwareMap, telemetry);
        waitForStart();
        while (opModeIsActive()) {
            driveTrain.driveAll(0.5);
        }
    }
}
