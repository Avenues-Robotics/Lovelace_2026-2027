package org.firstinspires.ftc.teamcode.Hardware;


import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.Utilities.Aiming;
import org.firstinspires.ftc.teamcode.logger.java.LoggerTelemetry;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class Drivetrain{

    //defining drivetrain motor variables
    private DcMotor BR;
    private DcMotor BL;
    private DcMotor FL;
    private DcMotor FR;

    //odometry wheels
    private DcMotorEx par; //parallel deadwheel
    private DcMotorEx perp; //perpendicular deadwheel

    private double r; //Variable that stores joystick movement/direction
    private double rotationPower;

    Follower follower;
    Pose robotPose;
    public Aiming aiming;





    public Drivetrain(HardwareMap hardwareMap){
            //Mapping motor variables to configured motors
            BR = hardwareMap.get(DcMotor.class, "BR");
            BL = hardwareMap.get(DcMotor.class, "BL");
            FL = hardwareMap.get(DcMotor.class, "FL");
            FR = hardwareMap.get(DcMotor.class, "FR");

            //motor settings
            FL.setDirection(DcMotorSimple.Direction.FORWARD);
            BL.setDirection(DcMotorSimple.Direction.FORWARD);
            FR.setDirection(DcMotorSimple.Direction.FORWARD);
            BR.setDirection(DcMotorSimple.Direction.FORWARD);


            BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

            follower = Constants.create(hardwareMap);

            aiming = new Aiming();
            robotPose = follower.pose();



    }

        //Drive method does the calculations for what power to set to the motors using joystick
        //input

    public void drive(double left_stick_x, double left_stick_y, double right_stick_x) {

        //TeleOp drivetrain/movement calculations using joystick controls
        r = Math.hypot(-left_stick_y, left_stick_x);
        double robotAngle = Math.atan2(-left_stick_y, left_stick_x) - Math.PI / 4;
        double rightX = -right_stick_x;
        final double v4 = r * Math.cos(robotAngle) + rightX;
        final double v3 = r * Math.sin(robotAngle) - rightX; //might have to change based on which ones
        final double v2 = r * Math.sin(robotAngle) + rightX; //were forward/backward last year, which was fr
        final double v1 = r * Math.cos(robotAngle) - rightX;

        BR.setPower(Range.clip(-v4, -1D, 1D));
        BL.setPower(Range.clip(-v3, -1D, 1D));
        FR.setPower(Range.clip(-v2, -1D, 1D));
        FL.setPower(Range.clip(-v1, -1D, 1D));

    }

//INDIVIDUAL WHEEL TESTING IF NEEDED
        /*
        public void y(){
            FL.setPower(.5);
        }
        public void a(){
            BR.setPower(.5);
        }
        public void b(){
            FR.setPower(.5);
        }
        public void x(){
            BL.setPower(.5);
        }
        public void off(){
            FL.setPower(0);
            BL.setPower(0);
            FR.setPower(0);
            BR.setPower(0);
        }

*/

        public double getX(){
            return robotPose.x();
        }

        public double getY(){
            return robotPose.y();
        }

        public void setPose(Pose pose) {
           follower.setPose(pose);
           follower.update();
           robotPose = follower.pose();
        }



      public void aim(){
          rotationPower = aiming.getPower(robotPose.x(), robotPose.y());
          //calculations are run in aiming class
          BR.setPower(rotationPower);
          BL.setPower(-rotationPower);
          FR.setPower(rotationPower);
          FL.setPower(-rotationPower);
        }



        public void telemetry(LoggerTelemetry telemetry){
            telemetry.addData(
                    "current x", follower.pose().x() +
                    "Current y " + follower.pose().y() + "heading", follower.pose().heading());

        }


        public void update(){
            follower.update();
            robotPose = follower.pose();
            // Milnd wuz hear
        }

    }
