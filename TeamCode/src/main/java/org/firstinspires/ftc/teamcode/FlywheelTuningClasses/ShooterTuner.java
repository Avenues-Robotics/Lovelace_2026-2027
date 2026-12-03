package org.firstinspires.ftc.teamcode.FlywheelTuningClasses;
/*
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.FlywheelTuningClasses.ShooterTunerPIDF;

@TeleOp (name = "ezras acutal tuning teleop")
@Config
public class ShooterTuner extends LinearOpMode {

    private DcMotorEx flywheel;
    private enum LauncherState {
        NORMAL,
        REVERSE,
        IDLE
    }
    private LauncherState state;
    public double currentV;
    public double curTargVel = 0;

    public double highV = 1500;
    public double lowV = 900;
    public static double kP = 0;
    public double kI = 0;
    public static double kD = 0;
    public static double kF = 0.00036900369;

    //TODO: Figure out launcher calculations

    ShooterTunerPIDF shooterPIDF;

    @Override
    public void runOpMode() {
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        flywheel.setDirection(DcMotorEx.Direction.REVERSE);
        flywheel.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        flywheel.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        shooterPIDF = new ShooterTunerPIDF(kP, kI, kD, kF);
        state = LauncherState.IDLE; //setting the state so it always starts idle when initializedshooterPIDF = new PIDF(SystemValues.shooter.P, SystemValues.shooter.I, SystemValues.shooter.D, SystemValues.shooter.F);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());


        waitForStart();
        while (opModeIsActive()){

            if(gamepad1.yWasPressed()) {
                if (curTargVel == highV) {
                    curTargVel = lowV;
                } else {
                    curTargVel = highV;
                }
            }

            if (gamepad1.left_trigger > 0.1) {
                flywheel.setPower(shooterPIDF.getPower(currentV));
            } else {
                flywheel.setVelocity(0);
            }


            currentV = flywheel.getVelocity();

            shooterPIDF.setTarget(curTargVel);
            telemetry.addData("curTargVel", curTargVel);
            telemetry.addData("error", shooterPIDF.getError());
            telemetry.addData("currentV", flywheel.getVelocity());
            telemetry.addData("power", shooterPIDF.getPower(currentV));
            telemetry.addData("kP", kP);
            telemetry.addData("kD", kD);
            telemetry.update();


        }
    }


 */
