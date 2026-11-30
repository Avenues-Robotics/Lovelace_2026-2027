package org.firstinspires.ftc.teamcode.TeleOp;

import com.pedropathing.drivetrain.Drivetrain;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Hardware.Gate;
import org.firstinspires.ftc.teamcode.Hardware.Intake;
import org.firstinspires.ftc.teamcode.Hardware.Limelight;
import org.firstinspires.ftc.teamcode.Hardware.Shooter;
import org.firstinspires.ftc.teamcode.Hardware.Transfer;

public class TestTeleop {
   /*
    private enum robotstate{
        INTAKE,
        OUTAKE,
        REVERSE,
        STOP

    }

    robotstate arrow;

    Intake intake;
    Shooter outake;
    Gate gate;
    Transfer transfer;
    Drivetrain wheels;

    @Override
    @TeleOp
    public void runOpMode() {
        intake = new Intake(hardwareMap);
        outake = new Shooter(hardwareMap);
        gate = new Gate(hardwareMap);
        transfer = new Transfer(hardwareMap);
        wheels = new Drivetrain(hardwareMap);


        waitForStart();
        while (opModeIsActive()){
            if(gamepad1.rightBumperWasPressed()){
                arrow=robotstate.INTAKE;
            }
            if(gamepad1.rightTriggerWasPressed()) {
                arrow = robotstate.OUTAKE;
            }
            if(gamepad1.x()){
                arrow=robotstate.REVERSE;
            }
            if(gamepad1.y()){
                arrow=robotstate.STOP;
            }
        }
    }

    */
}
