package org.firstinspires.ftc.teamcode.Auto;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.pedropathing.follower.Follower;


import org.firstinspires.ftc.teamcode.Hardware.Intake;
import org.firstinspires.ftc.teamcode.Hardware.Shooter;
import org.firstinspires.ftc.teamcode.Hardware.Transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;


import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.*;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;


import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;


@Autonomous
public class Blue_Auton_Path_Shoot_First extends OpMode {
    // DEFINE VARIABLES
    private Follower follower;
    // private double hiveAngle = 0; Use later when coding limelight
    private Intake intake;
    private Shooter shooter;


    private Transfer transfer;


    // DEFINE POSE DEGREES + TRANSFORMATION FROM RED AUTON PATHING TO BLUE SINCE IT'S A
    // SIMILAR PATH + TO SAVE TIME
    private final PoseFactory p = PoseFactory.degrees().mirrorAroundPoint(70.75, 70.75);


    // AUTONOMOUS PEDROPATHING COORDINATES AND HEADINGS
    private final Pose start = p.of(58.953, 9, 270);
    private final Pose park = p.of(14.750, 91.750, 345);
    private final Pose start_parkCtrl = p.of(33.750, 38.750, 0);


// NEXT COMPETITION COORDINATES (utilize after limelight is done)
//    private final Pose start_topHiveCtrl1 = p.of(0, 33.6473, 0);
//    private final Pose start_topHiveCtrl2 = p.of(33.4216, 126.9113, 0);
//    private final Pose bttmHive = p.of(58.1124, 26.4615, 90);
//    private final Pose topHive = p.of(58.11, 114.2359, 270);
//    private final Pose flwr1 = p.of(13.1739, 47.2422, 180);
//    private final Pose topHive_flwr1Ctrl = p.of(40.7444, 123.2354, 0);
//    private final Pose flwr1_topHiveCtrl = p.of(18.7045, 101.2356, 0);
//    private final Pose flwr2 = p.of(46.8104, 128.0914, 90);
//    private final Pose flwr2_bttmHiveCtrl = p.of(0.0096, 43.6829, 0);
//    private final Pose topHive_park= p.of(17.5016, 120.6864, 70);
//    private final Pose bttmHive_park = p.of(14.0085, 87.0825, 70);
//    private final Pose bttmHive_parkCtrl = p.of(9.968, 47.6967, 0);


    // AUTONOMOUS PEDROPATHING PATHS (this qualifier)
    public Path start_park() {
        return curve(start, start_parkCtrl, park).linear(start, park);
    }


    // AUTONOMOUS PEDROPATHING PATHS FOR NEXT COMPETITION (utilize after limelight is done)
//    public Path start_topHive() { // done
//        return curve(start, start_topHiveCtrl1, start_topHiveCtrl2, topHive).linear(start, topHive);
//    }


    //    public Path start_bttmHive() { // done
//        return line(start, bttmHive).linear(start, bttmHive);
//    }
//
//
//    public Path topHive_flwr1() { // done
//        return curve(topHive, flwr1_topHiveCtrl, flwr1).linear(topHive, flwr1);
//    }
//
//    public Path bttmHive_flwr1() { // done
//        return line(bttmHive, flwr1).linear(bttmHive, flwr1);
//    }
//
//    public Path flwr1_topHive() { // done
//        return curve(flwr1, flwr1_topHiveCtrl, topHive).linear(flwr1, topHive);
//    }
//
//    public Path flwr1_bttmHive() { // done
//        return line(flwr1, bttmHive).linear(flwr1, bttmHive);
//    }
//
//    public Path topHive_flwr2() { // done
//        return line(topHive, flwr2).linear(topHive, flwr2);
//    }
//
//    public Path bttmHive_flwr2() { // done
//        return curve(bttmHive, flwr2_bttmHiveCtrl,flwr2).linear(bttmHive,flwr2);
//    }
//
//    public Path flwr2_topHive() { // done
//        return line(flwr2, topHive).linear(flwr2, topHive);
//    }
//
//    public Path flwr2_bttmHive() { // done
//        return curve(flwr2, flwr2_bttmHiveCtrl, bttmHive).linear(flwr2, bttmHive);
//    }
//
//    public Path topHive_park() { // done
//        return line(topHive, topHive_park).linear(topHive, topHive_park);
//    }
//    public Path bttmHive_park() { // done
//        return curve(bttmHive, bttmHive_parkCtrl, bttmHive_park).linear(bttmHive, bttmHive_park);
//    }
//
//    // AUTONOMOUS PEDROPATHING HARDWARE COMMANDS
//
    public Command intakeIdle() {
        return instant(() -> {intake.idle(); intake.update(); });
    }


    public Command outtakeIdle() {
        return instant(() -> {shooter.idle(); shooter.update(); });
    }


    public Command transferIdle() {
        return instant(() -> {transfer.idle(); transfer.update(); });
    }
    public Command outtakeNormal() {
        return instant(() -> {shooter.normal(); shooter.update(); });
    }


    public Command shoot(double ms) {
        return sequential(
                instant(() -> {transfer.in(); transfer.update(); }),
                waitMs(ms),
                transferIdle()
        );
    }


    public Command intake(double ms) {
        return sequential(
                instant(() -> {intake.in(); intake.update(); }),
                waitMs(ms),
                intakeIdle()
        );
    }


    // AUTONOMOUS ROUTINE
    public Command autoRoutine() {
        return parallel(
                outtakeNormal(), // fix so that it changes into
                sequential(
                        shoot(3200),
                        follow(follower, start_park()),
                        outtakeIdle()


                )
        );
    }
//                    follow(follower, start_bttmHive()),
//                    conditional(
//                            () -> hiveAngle > 0, // placeholder value for hiveAngle
//                            sequential(
//                                follow(follower, flwr1_topHive()),
//                                shoot(3200), // shoot
//                                follow(follower, topHive_flwr2()),
//                                intake(3200)// intake
//                            ),
//                            sequential(
//                                follow(follower, flwr1_bttmHive()),
//                                shoot(3200),
//                                follow(follower, bttmHive_flwr2()),
//                                intake(3200) // intake
//                            )
//                    ),
//
//                    conditional(
//                            () -> hiveAngle > 0, // placeholder value for hiveAngle
//                            sequential(
//                                    follow(follower, flwr2_topHive()),
//                                    shoot(3200), // shoot
//                                    follow(follower, topHive_park()), // park
//                                    outtakeIdle()
//                            ),
//                            sequential(
//                                    follow(follower, flwr2_bttmHive()),
//                                    shoot(3200), // shoot
//                                    follow(follower, bttmHive_park()), // park
//                                    outtakeIdle()
//                            )
//                    );
//                );
//        );
//    }


    // INITIALIZE VARIABLES SO THE ROBOT CAN ACTUALLY READ THE CODE
    @Override
    public void init() {
        follower = Constants.create(hardwareMap); // Create Pedropathing constants from the
        // hardware map in the Constants class
        follower.setPose(start); // Tell robot the starting pose
        // connects links robot to hardware for auton
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        transfer = new Transfer(hardwareMap);
    }


    // START
    @Override
    public void start() {
        Scheduler.reset(); // Clears previous runs so that it doesn't interfere with rounds
        schedule(autoRoutine()); // Start auton pathing
    }


    // UPDATE
    @Override
    public void loop() {
        follower.update(); // Update what path to follow
        Scheduler.execute(); // Executes other commands relating to hardware (intake, shoot)
    }
}

