package Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import Assemblies.AutoBase;
import Assemblies.DriveTrainMecanum;
import Assemblies.Robot;

@Autonomous (name = "Drive Time Test", group = "Test")
public class DriveTimeTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap, telemetry);
        waitForStart();
        long start = System.nanoTime();
        robot.autoBase.turnBallCheck(robot, 0.1, 0.2, false, false);
        while (System.nanoTime() - start <= 1E9) {}
        robot.autoBase.forwardBallCheck(robot, 0.6, 10, false, false); // Goes 45 inches at this speed
    }
}
