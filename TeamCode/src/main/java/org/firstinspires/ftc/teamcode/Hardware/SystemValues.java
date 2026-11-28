package org.firstinspires.ftc.teamcode.Hardware;

public class SystemValues { //TODO DETERMINE THESE SPEEDS IN TESTING
    public static final double intakeSpeed = 1;
    public static final double outTakeSpeed = -1;

    public static final double gateOpenServoValue = 0.0;

    public static final double gateCloseServoValue = 1.0;

//    outtake kP = .5;
//    aiming kP = .3;

    public class Shooter {
        double kP = 0.5;
        double kI = 0.5;
        double kD = 0.5;
        double kF = 0.5;
    }

    public class Transfer{
        public static final double transferSpeed = 1;
        public static final double clearingSpeed = -1;
    }

    public class Intake{
        public static final double intakeSpeed = 1;
        public static final double clearingSpeed = -1;
    }

    public class Drivetrain{
        double kP = 1;
        double kI = 1;
        double kD = 1;
        double kF = 1;
    }


}

