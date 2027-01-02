package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Assemblies.Robot;

@TeleOp(name="FieldTeleOp", group="Linear OpMode")
public class PollinatorFieldTeleOp extends LinearOpMode {

    // Declare OpMode members for each of the 4 motors.
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor outtake_wheels = null;

    private DcMotor intake = null;
    private Servo pollenBlocker = null;
    private CRServo pollenPusher = null;
    private long start = System.nanoTime();
    private long pollenPushTimer = System.nanoTime();
    static final double MAX_POS     =  0.7;     // Maximum rotational position, opened position
    static final double MIN_POS     =  0.9;     // Minimum rotational position, closed position
    double spinnyPower = 0;

    @Override
    public void runOpMode() {
        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        outtake_wheels = hardwareMap.get(DcMotor.class, "outtake_wheels");
        intake = hardwareMap.get(DcMotor.class, "intake_motor");
        pollenBlocker = hardwareMap.get(Servo.class, "pollen_blocker");
        pollenPusher = hardwareMap.get(CRServo.class, "pollen_pusher");

        int yPressCounter = 0;
        int xPressCounter = 0;

        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        runtime.reset();
        pollenPusher.setPower(0);
        Robot robot = new Robot(hardwareMap, telemetry);

        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            double outtakePower;

            if(gamepad1.yWasPressed()){
                yPressCounter ++;
            }

            if(gamepad1.xWasPressed()){
                xPressCounter++;
            }

            if(yPressCounter%2 == 1){
                outtakePower = -0.7;
                if (System.nanoTime() - start >= 4E9) {
                    pollenBlocker.setPosition(MIN_POS);
                }
            }
            else{
                outtakePower = 0.0;
                pollenBlocker.setPosition(MAX_POS);
                start = System.nanoTime();
            }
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
                robot.driveTrain.imu.resetYaw();
            }
            robot.driveTrain.fieldOriented(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
            if (pollenPusher.getPower() == 0 && gamepad1.x) {
                pollenPushTimer = System.nanoTime();
            }

            if (gamepad1.left_trigger >= 0.05){
                spinnyPower = 1.0; // Makes the robot spit out whenever the right trigger is held
            }
            else if (gamepad1.right_trigger >= 0.05 || (outtakePower < 0 && pollenBlocker.getPosition() == MIN_POS)) {
                spinnyPower = -1.0; // Makes the robot intake whatever is in its container while the left trigger is held
            }
            else {
                spinnyPower = 0;
            }
            if (xPressCounter%2 == 1) {
            }
            telemetry.addData("Intake power", spinnyPower);
            telemetry.addData("Servo power", pollenPusher.getPower());
            telemetry.addData("Timer", pollenPushTimer - System.nanoTime());
            telemetry.addData("Left Front power", robot.driveTrain.leftFrontDrive.getPower());
            telemetry.addData("Left Back power", robot.driveTrain.leftBackDrive.getPower());
            telemetry.addData("Right Front power", robot.driveTrain.rightFrontDrive.getPower());
            telemetry.addData("Right Back power", robot.driveTrain.rightBackDrive.getPower());
            telemetry.update();
            outtake_wheels.setPower(outtakePower);
            intake.setPower(spinnyPower);
        }
    }
}