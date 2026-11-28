package org.firstinspires.ftc.teamcode.Hardware;

//These are imports, they let us use certain commands
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.CRServoImpl;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;


/*
classes can be public or private, public lets other classes control what goes on inside of the
class. Our intake class needs to be public so our OpMode (class that pulls everything together
and maps it to controls) can access each of the subsystems and run them when needed.
*/
public class Intake{

    private DcMotor intake; //defining our intake variable
    private CRServo RServo;
    private CRServo LServo;
    private enum IntakeState { //Our list of states Intake can be in
        IN,
        OUT,
        IDLE
    }
     //creating a variable that allows us to switch
    // states, and also sets the state to IDLE, so it is always stopped when we start the code

    private IntakeState state;

    public Intake(HardwareMap hardwareMap){ //This is a constructor! This is where we tell the
        // code what exactly we are coding (in this case a DcMotor we've named and configured as
        // "intake." Here we can also set specific motor settings such as reversing it. Passing
        // HardwareMap through it allows the intake to initalize it's own motors without needing
        // to extend linearOpMode, which is the OpMode's job
       intake = hardwareMap.get(DcMotor.class, "intake");
       RServo = hardwareMap.get(CRServo.class, "RServo");
       LServo = hardwareMap.get(CRServo.class, "LServo");

       intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
       LServo.setDirection(DcMotorSimple.Direction.REVERSE);
        state = IntakeState.IDLE; //setting the state so it always starts idle when initialized
   }

   //State setter methods
    public void in(){state = IntakeState.IN;}
    public void out(){
        state =IntakeState.OUT;
    }
    public void idle(){
        state = IntakeState.IDLE;
    }

    public void update(){ //changes state based on most recent input
        switch (state) { //Check state
            case IDLE: // if state is IDLE
                intake.setPower(0); //intake motor is off
                RServo.setPower(0);
                LServo.setPower(0);
                break;

            case IN: // If state is IN
                intake.setPower(1); //intake motor is on
                RServo.setPower(1);
                LServo.setPower(1);
                break;

            case OUT: // if state is OUT
                intake.setPower(-1); //intake motor is on (backwards)
                RServo.setPower(-1);
                LServo.setPower(-1);
                break;
            //TODO: determine intakeSpeed and clearing in testing

        }
    }

}
