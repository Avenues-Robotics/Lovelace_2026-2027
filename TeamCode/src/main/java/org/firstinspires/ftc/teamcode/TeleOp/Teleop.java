package org.firstinspires.ftc.teamcode.TeleOp;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Hardware.Drivetrain;
import org.firstinspires.ftc.teamcode.Hardware.Intake;
import org.firstinspires.ftc.teamcode.Hardware.Shooter;
import org.firstinspires.ftc.teamcode.Hardware.Transfer;
import org.firstinspires.ftc.teamcode.Utilities.Aiming;
import org.firstinspires.ftc.teamcode.Utilities.OpModeStorage;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;


@TeleOp
public class Teleop extends LinearOpMode {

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
    Drivetrain drivetrain;
    Intake intake;
    Transfer transfer;
    Shooter shooter;


    //TELEOP MAIN LOOP
    @Override
    public void runOpMode() {//When we press initialize...

        drivetrain = new Drivetrain(hardwareMap);
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        transfer = new Transfer(hardwareMap);

        drivetrain.setPose(OpModeStorage.autonomousEndPose);   // carry over from auto




        waitForStart();
        while (opModeIsActive()) {//While the code is running...

            //drivetrain movement
           // drivetrain.drive(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.right_stick_x);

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

            if (gamepad1.rightTriggerWasPressed()) { //firing trigger
                state = OpState.FIRING;
            }

            if(gamepad1.dpad_down){
                drivetrain.setPose(new Pose(8, 32, Math.toRadians(180)));
            }
/*
            if (gamepad1.x) { //firing (stop)
                state = OpState.IDLE;
            }


 */

            //MORE DRIVETRAIN TESTING
            /*
            if (gamepad1.x) {
                drivetrain.x();
            }
            if (gamepad1.a) {
                drivetrain.a();
            }
            if (gamepad1.y) {
                drivetrain.y(); // ezra's bf loves her very much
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
                    drivetrain.aim();
                    break;
            }
            switch (state) {
                case IDLE:
                    intake.idle();
                    transfer.idle();
                    shooter.idle();
                    //gate.close()
                    break;

                case CLEARING:
                    intake.out();
                    transfer.out();
                    //shooter.reverse();
                    //gate.open
                    break;


                case INTAKING:
                    intake.in();
                    //transfer.in();
                    //shooter.normal(); //TODO: switch to normal when done w sat testing
                    //gate.close();
                    break;

                case FIRING:
                    intake.in();
                    transfer.in(); // ezra likes kiwis
                    shooter.normal();
                    //gate.open();

            }



            intake.update();
            transfer.update();
            shooter.update();
            drivetrain.update();
            //gate.update();
            telemetry.addData("Current state", state);
            telemetry.addData("Robot X", drivetrain.getX());
            telemetry.addData("Robot Y", drivetrain.getY());
            telemetry.addData("Robot Heading", Math.toDegrees(drivetrain.robotPose.heading()));
            telemetry.update();
        }
    }
}





// if ezra was a bird shed be a pigeon