package org.firstinspires.ftc.teamcode.Utilities;

import org.firstinspires.ftc.teamcode.Hardware.Drivetrain;
import org.firstinspires.ftc.teamcode.Hardware.Limelight;
import org.firstinspires.ftc.teamcode.Hardware.SystemValues;
import org.firstinspires.ftc.teamcode.TeleOp.Teleop;

public class Aiming {

    private PIDF aimingPID;
    double targetX;
    double targetY;


public Aiming(){

    aimingPID = new PIDF(
            SystemValues.Drivetrain.kP,
            SystemValues.Drivetrain.kI,
            SystemValues.Drivetrain.kD,
            SystemValues.Drivetrain.kF);


    aimingPID.setTarget(0);

}


    public double getPower(double currentX, double currentY) {
        //Get the robot's current pose from odometry

        //TODO: Define goal's position dependent on current pos
        if (currentY < 70){ //for red
            targetX = 57.5;
            targetY = 51;
        }

        if (currentY > 70){ //for red
            targetX = 57.5;
            targetY = 88;
        }
//Calculate x/y offsets from goal
        double xOffset = targetX - currentX;
        double yOffset = targetY - currentY;

//Determine angle/distance to goal
        double angleToTarget = Math.atan2(yOffset, xOffset);
        double distanceToTarget = Math.hypot(xOffset, yOffset);
        return aimingPID.getPower(angleToTarget);

    }


}
