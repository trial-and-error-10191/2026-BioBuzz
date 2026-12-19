package org.firstinspires.ftc.teamcode.PIDExamples;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.PID.Gains;
import org.firstinspires.ftc.teamcode.PID.PidController;
import org.firstinspires.ftc.teamcode.PID.PidLaunchWheel;

@TeleOp(name="Manual Tuner", group="Linear OpMode")
public class MultiFunctionTuner extends LinearOpMode {

    /**
     * Rpm targets for testing gains within the current system.
     */
    public enum targets {
        Lowest(0),
        KindaLow(2000),
        KindaHigh(3000),
        Highest(4000);
        final float RPM;
        targets(float RPM) {
            this.RPM = RPM;
        }
    }

    /**
     * Working tuned gains. every gain here should work on the intended system.
     */
    public enum manuallyTunedGains {
        ZieglerNicholsGainOne(0.65f, 0.002863f, 51.675f);

        final float Kp;
        final float Ki;
        final float Kd;

        manuallyTunedGains(float Kp, float Ki ,float Kd) {
            this.Kp = Kp;
            this.Ki = Ki;
            this.Kd = Kd;
        }
    }

    /**
     * Tuning test modes <br> <br>
     *  ZieglerNichols is for the ZieglerNichols tuning method using the ultimateGain and oscillationPeriod class constants. <br> <br>
     *  Manual tuning allows a human controller to manually edit the gains while running. <br>
     */
    public enum mode {
        ZieglerNichols,
        Manual,
    }
    mode currentMode = mode.ZieglerNichols;

    /**
     * The ultimate gain, K(u) for the ZieglerNichols method tuning.
     */
    final float ultimateGain = 1.3f;

    /**
     * The oscillationPeriod (in ms, as all other time is) for the ZieglerNichols method tuning.
     */
    final float oscillationPeriod = 550f;

    @Override
    public void runOpMode() throws InterruptedException {
        waitForStart();

        PidController PID = new PidLaunchWheel(hardwareMap, targets.Lowest.RPM, 25);
        PID.gains = new Gains(0.65f,0.002836f,51.675f);

        while (opModeIsActive()) {

            // set the mode to either manual movement or zieglerNichols test
            if (gamepad1.left_stick_button) {
                currentMode = mode.ZieglerNichols;
            } else if (gamepad1.right_stick_button) {
                currentMode = mode.Manual;
            }

            // set the target position to reach.
            if (gamepad1.a) {
                PID.updateTarget(targets.Lowest.RPM);
            }
            if (gamepad1.b) {
                PID.updateTarget(targets.KindaLow.RPM);
            }
            if (gamepad1.x) {
                PID.updateTarget(targets.KindaHigh.RPM);
            }
            if (gamepad1.y) {
                PID.updateTarget(targets.Highest.RPM);
            }

            // allows tuning the PID values manually, NOT RECOMMENDED, but possible given time.
            if (currentMode == mode.Manual) {
                PID.gains.Kp += (0.000005f * gamepad1.left_stick_y);
                PID.gains.Ki += (0.0000005f * gamepad1.right_stick_y);
                PID.gains.Kd += (0.00000005f * (gamepad1.left_trigger - gamepad1.right_trigger));

                if (PID.gains.Kp < 0f) {PID.gains.Kp = 0;}
                if (PID.gains.Ki < 0f) {PID.gains.Ki = 0;}
                if ( PID.gains.Kd < 0f) { PID.gains.Kd = 0;}

                PID.getDashboardTelemetry().addData("P", PID.gains.Kp);
                PID.getDashboardTelemetry().addData("I", PID.gains.Ki);
                PID.getDashboardTelemetry().addData("D", PID.gains.Kd);
            }

            // set the gains based upon the "Classic PID" calculations for P, I, and D as per https://en.wikipedia.org/wiki/Ziegler%E2%80%93Nichols_method, using the ultimateGain and oscillationPeriod class values.
            if (currentMode == mode.ZieglerNichols) {
                PID.gains.Reconstruct(ultimateGain * 0.6f, 1.2f * (ultimateGain / oscillationPeriod), 0.075f * ultimateGain * oscillationPeriod);
            }

            // run the iteration function and update the dashboard telemetry.
            PID.Loop();
            PID.getDashboardTelemetry().update();
        }
    }
}
