package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

@TeleOp(name="FieldTeleOp", group="Linear OpMode")
public class PollinatorFieldTeleOp extends LinearOpMode {

    // Declare OpMode members for each of the 4 motors.
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor frontLeftDrive = null;
    private DcMotor backLeftDrive = null;
    private DcMotor frontRightDrive = null;
    private DcMotor backRightDrive = null;
    private DcMotor outtake_wheels = null;

    private DcMotor intake = null;
    private Servo pollenBlocker = null;
    private CRServo pollenPusher = null;
    private long start = System.nanoTime();
    private long pollenPushTimer = System.nanoTime();
    static final double MAX_POS     =  0.7;     // Maximum rotational position, opened position
    static final double MIN_POS     =  0.9;     // Minimum rotational position, closed position
    private IMU imu = null;
    double angles = 0;
    double spinnyPower = 0;

    @Override
    public void runOpMode() {

        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        frontLeftDrive = hardwareMap.get(DcMotor.class, "front_left_drive");
        backLeftDrive = hardwareMap.get(DcMotor.class, "back_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        backRightDrive = hardwareMap.get(DcMotor.class, "back_right_drive");
        outtake_wheels = hardwareMap.get(DcMotor.class, "outtake_wheels");
        intake = hardwareMap.get(DcMotor.class, "intake_motor");
        pollenBlocker = hardwareMap.get(Servo.class, "pollen_blocker");
        pollenPusher = hardwareMap.get(CRServo.class, "pollen_pusher");

        RevHubOrientationOnRobot.LogoFacingDirection logoDirection = RevHubOrientationOnRobot.LogoFacingDirection.RIGHT;
        RevHubOrientationOnRobot.UsbFacingDirection  usbDirection  = RevHubOrientationOnRobot.UsbFacingDirection.UP;
        RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(logoDirection, usbDirection);

        // ########################################################################################
        // !!!            IMPORTANT Drive Information. Test your motor directions.            !!!!!
        // ########################################################################################
        // Most robots need the motors on one side to be reversed to drive forward.
        // The motor reversals shown here are for a "direct drive" robot (the wheels turn the same direction as the motor shaft)
        // If your robot has additional gear reductions or uses a right-angled drive, it's important to ensure
        // that your motors are turning in the correct direction.  So, start out with the reversals here, BUT
        // when you first test your robot, push the left joystick forward and observe the direction the wheels turn.
        // Reverse the direction (flip FORWARD <-> REVERSE ) of any wheel that runs backward
        // Keep testing until ALL the wheels move the robot forward when you push the left joystick forward.
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.REVERSE);

        int yPressCounter = 0;

        // Now initialize the IMU with this mounting orientation
        // This sample expects the IMU to be in a REV Hub and named "imu".
        imu = hardwareMap.get(IMU.class, "imu");
        imu.initialize(new IMU.Parameters(orientationOnRobot));

        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        runtime.reset();

        int xPressCounter = 0;
        pollenPusher.setPower(0);

        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            YawPitchRollAngles orientation = imu.getRobotYawPitchRollAngles();
            angles = -orientation.getYaw(AngleUnit.RADIANS);

            double fieldStrafe = gamepad1.left_stick_x;
            double fieldForward = -gamepad1.left_stick_y;
            double fieldTurn = gamepad1.right_stick_x;

            double robotForward = fieldForward * Math.cos(angles) + fieldStrafe * Math.sin(angles);
            double robotStrafe = fieldStrafe * Math.cos(angles) - fieldForward * Math.sin(angles);
            double robotTurn = fieldTurn;

            double leftFrontPower = 0;
            double rightFrontPower = 0;
            double leftBackPower = 0;
            double rightBackPower = 0;


            double max;
            double outtakePower;

            double deadzone = 0.25;

            if (Math.abs(robotForward) > deadzone || Math.abs(robotStrafe) > deadzone || Math.abs(robotTurn) > deadzone) {
                leftFrontPower = robotForward + robotStrafe + robotTurn;
                rightFrontPower = robotForward - robotStrafe - robotTurn;
                leftBackPower = robotForward - robotStrafe + robotTurn;
                rightBackPower = robotForward + robotStrafe - robotTurn;
            }

            // Normalize the values so no wheel power exceeds 100%
            // This ensures that the robot maintains the desired motion.
            max = Math.max(Math.abs(leftFrontPower), Math.abs(rightFrontPower));
            max = Math.max(max, Math.abs(leftBackPower));
            max = Math.max(max, Math.abs(rightBackPower));

            if (max > 1.0) {
                leftFrontPower  /= max;
                rightFrontPower /= max;
                leftBackPower   /= max;
                rightBackPower  /= max;
            }

            // This is test code:
            //
            // Uncomment the following code to test your motor directions.
            // Each button should make the corresponding motor run FORWARD.
            //   1) First get all the motors to take to correct positions on the robot
            //      by adjusting your Robot Configuration if necessary.
            //   2) Then make sure they run in the correct direction by modifying the
            //      the setDirection() calls above.
            // Once the correct motors move in the correct direction re-comment this code.

            /*
            frontLeftPower  = gamepad1.x ? 1.0 : 0.0;  // X gamepad
            backLeftPower   = gamepad1.a ? 1.0 : 0.0;  // A gamepad
            frontRightPower = gamepad1.y ? 1.0 : 0.0;  // Y gamepad
            backRightPower  = gamepad1.b ? 1.0 : 0.0;  // B gamepad
            */
            if(gamepad1.yWasPressed()){
                yPressCounter ++;
            }

            // Show the elapsed game time and wheel power.
            telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.addData("Front left/Right", "%4.2f, %4.2f", leftFrontPower, rightFrontPower);
            telemetry.addData("Back  left/Right", "%4.2f, %4.2f", leftBackPower, rightBackPower);

            if(gamepad1.xWasPressed()){
                xPressCounter++;
            }

            if(yPressCounter%2 == 1){
                outtakePower = -0.525;
                if (System.nanoTime() - start >= 3E9) {
                    pollenBlocker.setPosition(MIN_POS);
                }
            }
            else{
                outtakePower = 0.0;
                pollenBlocker.setPosition(MAX_POS);
                start = System.nanoTime();
            }
            // Send calculated power to wheels
            double sensitivity = 0.65;
            // The next four lines gives the calculated power to each part.
            frontLeftDrive.setPower(leftFrontPower * sensitivity);
            frontRightDrive.setPower(rightFrontPower * sensitivity);
            backLeftDrive.setPower(leftBackPower * sensitivity);
            backRightDrive.setPower(rightBackPower * sensitivity);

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
            if (gamepad1.dpad_up) {
                imu.resetYaw();
            }
            if (pollenPusher.getPower() == 0 && gamepad1.x) {
                pollenPushTimer = System.nanoTime();
            }

            if (gamepad1.left_trigger >= 0.05){
                spinnyPower = -1.0; // Makes the robot spit out whenever the right trigger is held
            }
            else if (gamepad1.right_trigger >= 0.05 || (outtakePower < 0 && pollenBlocker.getPosition() == MIN_POS)) {
                spinnyPower = 1.0; // Makes the robot intake whatever is in its container while the left trigger is held
            }
            else {
                spinnyPower = 0;
            }
            if (xPressCounter%2 == 1) {
            }
            telemetry.addData("Intake power", spinnyPower);
            telemetry.addData("Servo power", pollenPusher.getPower());
            telemetry.addData("Timer", pollenPushTimer - System.nanoTime());
            telemetry.update();
            outtake_wheels.setPower(outtakePower);
            intake.setPower(spinnyPower);
        }
    }
}