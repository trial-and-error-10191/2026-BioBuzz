package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Robot {
    Launcher launcher = null;
    //DriveTrain driveTrain = null;

    public Robot(HardwareMap hwMap, Telemetry telemetry) {
        launcher = new Launcher(hwMap, telemetry);
        //driveTrain = new DriveTrain(hwMap, telemetry);
    }

    public void update(Gamepad gp1, Gamepad gp2) {
        launcher.update(gp1, gp2);
        //driveTrain.update(gp1, gp2);
    }
}
