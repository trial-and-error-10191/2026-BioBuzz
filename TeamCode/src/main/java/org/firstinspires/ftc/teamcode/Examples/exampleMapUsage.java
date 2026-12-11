package org.firstinspires.ftc.teamcode.Examples;

import android.util.Pair;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.Map.*;

public class exampleMapUsage extends LinearOpMode {

    DcMotor leftFront, rightFront, leftBack, rightBack;

    // configuration for the motors
    MecanumMap.MecanumMapConfig motorConfiguration = new MecanumMap.MecanumMapConfig(2f, 300f, leftFront, rightFront, leftBack, rightBack);

    // configuration for the non-drivetrain specific robot components
    MapBase.robotConfig robotConfiguration = new MapBase.robotConfig(
            new Pose3D(new Position(), new YawPitchRollAngles(AngleUnit.DEGREES,0,0,0,0)), // camera position relative to the robot.
            new Pose3D(new Position(), new YawPitchRollAngles(AngleUnit.DEGREES, 0,0,0,0))); // initial robot position in the field.

    MecanumMap myMap = new MecanumMap(motorConfiguration, robotConfiguration);

    @Override
    public void runOpMode() throws InterruptedException {

        // register april tag position on field.
        myMap.addAprilTagPoses(new Pair<>(3, new Pose3D(new Position(), new YawPitchRollAngles(AngleUnit.DEGREES,0,0,0, 0))));

        waitForStart();

        while (opModeIsActive()) {

        }
    }
}
