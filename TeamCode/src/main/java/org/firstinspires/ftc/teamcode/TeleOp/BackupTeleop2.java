
package org.firstinspires.ftc.teamcode.TeleOp;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Hardware.Drivetrain2;
import org.firstinspires.ftc.teamcode.Hardware.Intake;
import org.firstinspires.ftc.teamcode.Hardware.Shooter;
import org.firstinspires.ftc.teamcode.Hardware.Transfer;


//REMOVE ALL REFRENCES TO POSES OR FOLLOWER IN DRIVETRAIN CLASS
@Config
@TeleOp
public class BackupTeleop2 extends LinearOpMode {

    private enum OpState { //states our opmode can be in using subsystems
        INTAKING,
        IDLE,
        CLEARING,
        FIRING,
    }

    private enum OpDriveState { //driving states our opmode can be in
        AIMING,
        MANUAL
    }

    private OpState state = OpState.IDLE;
    private OpDriveState drivestate = OpDriveState.MANUAL;

    //creating subsystem variables that we can control (just like the motors in the subsystems!)
    Drivetrain2 drivetrain;
    Intake intake;
    Transfer transfer;
    Shooter shooter;
    public static int velocity = 1000;

    //TELEOP MAIN LOOP
    @Override
    public void runOpMode() {//When we press initialize...

        FtcDashboard dashboard = FtcDashboard.getInstance();
        Telemetry dashboardTelemetry = dashboard.getTelemetry();
        drivetrain = new Drivetrain2(hardwareMap);
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        transfer = new Transfer(hardwareMap);





        waitForStart();
        while (opModeIsActive()) {//While the code is running...


            //TODO: ensure joysticks override aiming mechanism in testing
            if (gamepad1.leftTriggerWasPressed()) { //aiming button
                if (drivestate == OpDriveState.MANUAL) {
                    drivestate = OpDriveState.AIMING;
                } else {
                    drivestate = OpDriveState.MANUAL;
                }
            }

            //other subsystem controls
            if (gamepad1.rightBumperWasPressed()) { //intake button
                if (state == OpState.INTAKING) {
                    state = OpState.IDLE;
                } else {
                    state = OpState.INTAKING;
                }
            }

            if (gamepad1.leftBumperWasPressed()) { //clearing button
                if (state == OpState.CLEARING) {
                    state = OpState.IDLE;
                } else {
                    state = OpState.CLEARING;
                }
            }


            if (gamepad1.xWasPressed()) { //firing
                if (state == OpState.FIRING){
                    state = OpState.IDLE;
                }
                else{
                    state = OpState.FIRING;
                }
            }


            if (gamepad1.a) { //all subsystems off except flywheel
                state = OpState.IDLE;
            }

            if(gamepad1.bWasPressed()){
                shooter.normal();
            }
            if(gamepad1.yWasPressed()){
                shooter.idle();
            }
            if (gamepad1.dpadUpWasPressed()){velocity += 50;}
            if (gamepad1.dpadDownWasPressed()){velocity -= 50;}




            //DRIVETRAIN TESTING IF NEEDED
            /*
            if (gamepad1.x) {
                drivetrain.x();
            }
            if (gamepad1.a) {
                drivetrain.a();
            }
            if (gamepad1.y) {
                drivetrain.y();
            }
            if (gamepad1.b) {
                drivetrain.b();
            }
            if(gamepad1.dpad_down){
                drivetrain.off();
            }
*/

            boolean driverOverride =
                    Math.abs(gamepad1.left_stick_x) > 0.1 ||
                            Math.abs(gamepad1.left_stick_y) > 0.1 ||
                            Math.abs(gamepad1.right_stick_x) > 0.1;

            if (driverOverride) {
                drivestate = OpDriveState.MANUAL;
            }


            switch(drivestate){
                case MANUAL:
                    drivetrain.drive(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.right_stick_x);
                    break;
                case AIMING:
                    //drivetrain.aim();
                    break;
            }
            switch (state) {
                case IDLE:
                    intake.idle();
                    transfer.idle();
                    //gate.close()
                    break;

                case CLEARING:
                    intake.out();
                    transfer.out();
                    shooter.reverse();
                    //gate.open

                    break;


                case INTAKING:
                    intake.in();
                    //gate.close();
                    break;

                case FIRING:
                    transfer.in();
                    //gate.open();

            }



            intake.update();
            transfer.update();
            shooter.setTargetV(velocity);
            shooter.update();
            drivetrain.update();
            //gate.update();
            telemetry.addData("Current state", state);
            telemetry.addData("CurrentV", shooter.getCurrentV());
            telemetry.addData("TargetV", shooter.getTargetV());
            telemetry.addData("FlywheelPos", shooter.getCurrentFlyPos());
            telemetry.addData("shooter state", shooter.getStateName());
            telemetry.addData("flywheel power", shooter.getPower());
            telemetry.addData("velocity", velocity);
            dashboardTelemetry.update();


            telemetry.update();

        }
    }
}





