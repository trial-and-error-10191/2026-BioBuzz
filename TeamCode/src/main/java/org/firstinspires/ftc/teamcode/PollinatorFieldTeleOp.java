//package org.firstinspires.ftc.teamcode;
//
//import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.IMU;
//import com.qualcomm.robotcore.hardware.Servo;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
//
///*
// * This file contains an example of a Linear "OpMode".
// * An OpMode is a 'program' that runs in either the autonomous or the teleop period of an FTC match.
// * The names of OpModes appear on the menu of the FTC Driver Station.
// * When a selection is made from the menu, the corresponding OpMode is executed.
// *
// * This particular OpMode illustrates driving a 4-motor Omni-Directional (or Holonomic) robot.
// * This code will work with either a Mecanum-Drive or an X-Drive train.
// * Both of these drives are illustrated at https://gm0.org/en/latest/docs/robot-design/drivetrains/holonomic.html
// * Note that a Mecanum drive must display an X roller-pattern when viewed from above.
// *
// * Also note that it is critical to set the correct rotation direction for each motor.  See details below.
// *
// * Holonomic drives provide the ability for the robot to move in three axes (directions) simultaneously.
// * Each motion axis is controlled by one Joystick axis.
// *
// * 1) Axial:    Driving forward and backward               Left-joystick Forward/Backward
// * 2) Lateral:  Strafing right and left                     Left-joystick Right and Left
// * 3) Yaw:      Rotating Clockwise and counter clockwise    Right-joystick Right and Left
// *
// * This code is written assuming that the right-side motors need to be reversed for the robot to drive forward.
// * When you first test your robot, if it moves backward when you push the left stick forward, then you must flip
// * the direction of all 4 motors (see code below).
// *
// * Use Android Studio to Copy this Class, and Paste it into your team's code folder with a new name.
// * Remove or comment out the @Disabled line to add this OpMode to the Driver Station OpMode list
// */
//
//@TeleOp(name="The_Wasp", group="Linear OpMode")
//public class PollinatorFieldTeleOp extends LinearOpMode {
//
//    // Declare OpMode members for each of the 4 motors.
//    private ElapsedTime runtime = new ElapsedTime();
//    private DcMotor frontLeftDrive = null;
//    private DcMotor backLeftDrive = null;
//    private DcMotor frontRightDrive = null;
//    private DcMotor backRightDrive = null;
//    private DcMotor outtake_wheels = null;
//
//    private DcMotor intake = null;
//    private Servo pollenBlocker = null;
//    long start = System.nanoTime();
//    static final double MAX_POS     =  1.0;     // Maximum rotational position
//    static final double MIN_POS     =  0.6;     // Minimum rotational position
//    private IMU imu = null;
//    double angles = 0;
//
//    @Override
//    public void runOpMode() {
//
//        // Initialize the hardware variables. Note that the strings used here must correspond
//        // to the names assigned during the robot configuration step on the DS or RC devices.
//        frontLeftDrive = hardwareMap.get(DcMotor.class, "front_left_drive");
//        backLeftDrive = hardwareMap.get(DcMotor.class, "back_left_drive");
//        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
//        backRightDrive = hardwareMap.get(DcMotor.class, "back_right_drive");
//        outtake_wheels = hardwareMap.get(DcMotor.class, "outtake_wheels");
//        intake = hardwareMap.get(DcMotor.class, "intake_motor");
//        pollenBlocker = hardwareMap.get(Servo.class, "pollen_blocker");
//
//        RevHubOrientationOnRobot.LogoFacingDirection logoDirection = RevHubOrientationOnRobot.LogoFacingDirection.RIGHT;
//        RevHubOrientationOnRobot.UsbFacingDirection  usbDirection  = RevHubOrientationOnRobot.UsbFacingDirection.UP;
//        RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(logoDirection, usbDirection);
//
//        // ########################################################################################
//        // !!!            IMPORTANT Drive Information. Test your motor directions.            !!!!!
//        // ########################################################################################
//        // Most robots need the motors on one side to be reversed to drive forward.
//        // The motor reversals shown here are for a "direct drive" robot (the wheels turn the same direction as the motor shaft)
//        // If your robot has additional gear reductions or uses a right-angled drive, it's important to ensure
//        // that your motors are turning in the correct direction.  So, start out with the reversals here, BUT
//        // when you first test your robot, push the left joystick forward and observe the direction the wheels turn.
//        // Reverse the direction (flip FORWARD <-> REVERSE ) of any wheel that runs backward
//        // Keep testing until ALL the wheels move the robot forward when you push the left joystick forward.
//        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
//        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
//        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
//        backRightDrive.setDirection(DcMotor.Direction.REVERSE);
//
//        int yPressCounter = 0;
//
//        // Now initialize the IMU with this mounting orientation
//        // This sample expects the IMU to be in a REV Hub and named "imu".
//        imu = hardwareMap.get(IMU.class, "imu");
//        imu.initialize(new IMU.Parameters(orientationOnRobot));
//
//        // Wait for the game to start (driver presses START)
//        telemetry.addData("Status", "Initialized");
//        telemetry.update();
//
//        waitForStart();
//        runtime.reset();
//
//        int aPressCounter = 0;
//
//        // run until the end of the match (driver presses STOP)
//        while (opModeIsActive()) {
//            YawPitchRollAngles orientation = imu.getRobotYawPitchRollAngles();
//            angles = -orientation.getYaw(AngleUnit.RADIANS);
//
//            double fieldStrafe = gamepad1.left_stick_x;
//            double fieldForward = -gamepad1.left_stick_y;
//            double fieldTurn = gamepad1.right_stick_x;
//
//            double robotForward = fieldForward * Math.cos(angles) + fieldStrafe * Math.sin(angles);
//            double robotStrafe = fieldStrafe * Math.cos(angles) - fieldForward * Math.sin(angles);
//            double robotTurn = fieldTurn;
//
//            double frontLeftPower = 0;
//            double frontRightPower = 0;
//            double backLeftPower = 0;
//            double backRightPower = 0;
//
//            double max;
//
//            double spinnyPower;
//            double outtakePower;
//
//            double dead_zone = 0.25;
//
//            if (Math.abs(-gamepad1.left_stick_y) < dead_zone) {
//                axial = 0;
//            }
//            if (Math.abs(-gamepad1.left_stick_x) < dead_zone) {
//                lateral = 0;
//            }
//            if (Math.abs(-gamepad1.right_stick_x) < dead_zone) {
//                yaw = 0;
//            }
//
//            // Normalize the values so no wheel power exceeds 100%
//            // This ensures that the robot maintains the desired motion.
//            max = Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower));
//            max = Math.max(max, Math.abs(backLeftPower));
//            max = Math.max(max, Math.abs(backRightPower));
//
//            if (max > 1.0) {
//                frontLeftPower  /= max;
//                frontRightPower /= max;
//                backLeftPower   /= max;
//                backRightPower  /= max;
//            }
//
//            // This is test code:
//            //
//            // Uncomment the following code to test your motor directions.
//            // Each button should make the corresponding motor run FORWARD.
//            //   1) First get all the motors to take to correct positions on the robot
//            //      by adjusting your Robot Configuration if necessary.
//            //   2) Then make sure they run in the correct direction by modifying the
//            //      the setDirection() calls above.
//            // Once the correct motors move in the correct direction re-comment this code.
//
//            /*
//            frontLeftPower  = gamepad1.x ? 1.0 : 0.0;  // X gamepad
//            backLeftPower   = gamepad1.a ? 1.0 : 0.0;  // A gamepad
//            frontRightPower = gamepad1.y ? 1.0 : 0.0;  // Y gamepad
//            backRightPower  = gamepad1.b ? 1.0 : 0.0;  // B gamepad
//            */
//            if(gamepad1.yWasPressed()){
//                yPressCounter ++;
//            }
//
//
//            if(yPressCounter%2 == 1){
//                outtakePower = -0.5;
//                start = System.nanoTime();
//                if (System.nanoTime() - start >= 2E9) {
//                    pollenBlocker.setPosition(MAX_POS);
//                }
//            }
//            else{
//                outtakePower = 0.0;
//                pollenBlocker.setPosition(MIN_POS);
//            }
//
//
//            // Send calculated power to wheels
//            frontLeftDrive.setPower(frontLeftPower);
//            frontRightDrive.setPower(frontRightPower);
//            backLeftDrive.setPower(backLeftPower);
//            backRightDrive.setPower(backRightPower);
//            outtake_wheels.setPower(outtakePower);
//
//            // Show the elapsed game time and wheel power.
//            telemetry.addData("Status", "Run Time: " + runtime.toString());
//            telemetry.addData("Front left/Right", "%4.2f, %4.2f", frontLeftPower, frontRightPower);
//            telemetry.addData("Back  left/Right", "%4.2f, %4.2f", backLeftPower, backRightPower);
//            telemetry.update();
//
//            if(gamepad1.aWasPressed()){
//                aPressCounter++;
//            }
//
//            if(aPressCounter%2 == 1){
//                spinnyPower = 1.0;
//            }
//            else{
//                spinnyPower = 0.0;
//            }
//            intake.setPower(spinnyPower);
//
//        }
//    }}