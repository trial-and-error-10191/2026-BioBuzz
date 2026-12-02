package org.firstinspires.ftc.teamcode.Examples;

import android.util.Pair;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.Map.MecanumMap;

public class exampleMapUsage extends LinearOpMode {

    MecanumMap myMap = new MecanumMap(new MecanumMap.MecanumMapConfig());

    @Override
    public void runOpMode() throws InterruptedException {
        myMap.addAprilTagPoses(new Pair<>(3, new Pose3D(new Position(), new YawPitchRollAngles(AngleUnit.DEGREES,0,0,0, 0))));

        waitForStart();

        while (opModeIsActive()) {

        }
    }
}
