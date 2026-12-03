package org.firstinspires.ftc.teamcode.Utilities;


import com.pedropathing.math.Pose;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Hardware.Drivetrain;
import org.firstinspires.ftc.teamcode.Hardware.Limelight;
import org.firstinspires.ftc.teamcode.Hardware.SystemValues;
import org.firstinspires.ftc.teamcode.TeleOp.Teleop;

import org.firstinspires.ftc.teamcode.logger.java.Configurable;
import org.firstinspires.ftc.teamcode.logger.java.LoggerTelemetry;

@Configurable
public class Aiming {

    private PIDF aimingPID;
    double targetX;
    double targetY;
    double headingError;

    public static double kP = 0;
    public static double kI = 0;
    public static double kD = 0;
    public static double kF = 0.1;

    double angleToTarget;



    public Aiming(){

        aimingPID = new PIDF(
                kP,
                kI,
                kD,
                kF);


        aimingPID.setTarget(0);

    }


    public double getPower(Pose robotPose) {
        //Get the robot's current pose from odometry

        //TODO: Define goal's position dependent on current pos
        if (robotPose.y() < 70){ //for red
            targetX = 0;
            targetY = 0;
        }

        if (robotPose.y() > 70){ //for red
            targetX = 0;
            targetY = 142;
        }
//Calculate x/y offsets from goal
        double xOffset = targetX - robotPose.x();
        double yOffset = targetY - robotPose.y();

//Determine angle/distance to goal
        angleToTarget = Math.atan2(yOffset, xOffset);

        headingError = angleToTarget - robotPose.heading();
       // headingError = Math.atan2(Math.sin(headingError), Math.cos(headingError));

        double distanceToTarget = Math.hypot(xOffset, yOffset);
        return aimingPID.getPower(angleToTarget);

    }

    public void telemetry(Telemetry telemetry){
         telemetry.addData("angleToTarget", angleToTarget);
         telemetry.addData("error", aimingPID.getError());
    }

    public void telemetry(LoggerTelemetry telemetry){
        telemetry.addData("angleToTarget", angleToTarget);
        telemetry.addData("error", aimingPID.getError());
    }


}
