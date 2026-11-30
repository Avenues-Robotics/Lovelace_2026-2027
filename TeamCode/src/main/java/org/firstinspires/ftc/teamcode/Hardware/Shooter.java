package org.firstinspires.ftc.teamcode.Hardware;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Utilities.PIDF;

public class Shooter {

    private DcMotorEx flywheel;
    private enum LauncherState {
        NORMAL,
        REVERSE,
        IDLE
    }
    private LauncherState state;
    double currentV;
    double targetV;

    //TODO: Figure out launcher calculations
    //targetV = calculations using odometry

    PIDF shooterPIDF;


    public Shooter(HardwareMap hardwareMap){
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        flywheel.setDirection(DcMotorEx.Direction.REVERSE);
        flywheel.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        flywheel.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        state = LauncherState.IDLE; //setting the state so it always starts idle when initialized
        //shooterPIDF = new PIDF(SystemValues.shooter.P, SystemValues.shooter.I, SystemValues.shooter.D, SystemValues.shooter.F);

    }

    public double getCurrentV(){
        return currentV;
    }
    public double getTargetV(){
        return targetV;
    }
    public double getCurrentFlyPos(){
        return flywheel.getCurrentPosition();
    }

    public double setTargetV(double velocity){
        targetV = velocity;
        return targetV;
    }
    public String getStateName() { return state.toString(); }
    public double getPower() { return flywheel.getPower(); }

    //State setter methods
    public void normal(){
        state = LauncherState.NORMAL;}
    public void reverse(){
        state = LauncherState.REVERSE;
    }
    public void idle(){
        state = LauncherState.IDLE;
    }

    public void update(){
        switch (state) {
            case IDLE:
                flywheel.setPower(0);
                break;

            case NORMAL:
                //flywheel.setPower(shooterPIDF.getPower(currentV));
                flywheel.setVelocity(targetV);
                break;

            case REVERSE:
                //flywheel.setPower(SystemValues.shooter.clearingSpeed);
                flywheel.setVelocity(-1100); //FOR TESTING ON SAT
                break;
            //TODO: determine clearing speed in testing

        }
        currentV = flywheel.getVelocity();
    }

}
