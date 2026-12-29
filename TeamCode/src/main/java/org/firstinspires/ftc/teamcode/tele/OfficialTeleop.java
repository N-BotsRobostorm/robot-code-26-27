package org.firstinspires.ftc.teamcode.tele;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Feeder;
import org.firstinspires.ftc.teamcode.subsystems.FlowerBar;
import org.firstinspires.ftc.teamcode.subsystems.Gate;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.PedroDriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.util.DebouncedToggle;

@TeleOp(name = "Teleop")
public class OfficialTeleop extends LinearOpMode{

    public PedroDriveTrain drive = new PedroDriveTrain();
    public Feeder uptoyou = new Feeder();
    public Intake intake = new Intake();
    public FlowerBar flowerBar = new FlowerBar();
    public Turret turret = new Turret();
    public Shooter launcher = new Shooter();
    public Gate gate = new Gate();
    public Follower follower;

    //toggles and buttons

    private final DebouncedToggle intakeToggle = new DebouncedToggle(BUTTON_DEBOUNCE_MS);
    private final DebouncedToggle launcherToggle = new DebouncedToggle(BUTTON_DEBOUNCE_MS);
    private final DebouncedToggle feederToggle = new DebouncedToggle(BUTTON_DEBOUNCE_MS);

    private final DebouncedToggle gateToggle = new DebouncedToggle(BUTTON_DEBOUNCE_MS);

    private final DebouncedToggle aimToggle = new DebouncedToggle(BUTTON_DEBOUNCE_MS);

    private final DebouncedToggle flowerbarToggle = new DebouncedToggle(BUTTON_DEBOUNCE_MS);

    private static final long   BUTTON_DEBOUNCE_MS = 200;
    private static final double TRIGGER_THRESHOLD = 0.3;



    @Override
    public void runOpMode(){

        initHardware();

        waitForStart();

        while (opModeIsActive()) {
            drive.driveFieldRelative(-gamepad1.left_stick_x, -gamepad1.left_stick_y, -gamepad1.right_stick_x);
            handleMechanisms();
            updateTelemetry();
        }
    };

    public void initHardware(){
        follower = Constants.create(hardwareMap);

        drive.init(hardwareMap, follower.pose());
        uptoyou.init(hardwareMap);
        launcher.init(hardwareMap);
        intake.init(hardwareMap);
        flowerBar.init(hardwareMap);
        turret.init(hardwareMap);
        gate.init(hardwareMap);
    }

    public void handleMechanisms(){
        boolean intakeState = intakeToggle.update(gamepad2.a);
        boolean feederState = feederToggle.update(gamepad2.b);
        boolean launcherState = launcherToggle.update(gamepad2.right_trigger >= TRIGGER_THRESHOLD);
        boolean autoAimState = aimToggle.update(gamepad2.left_trigger >= TRIGGER_THRESHOLD);
        boolean flowerBarState = flowerbarToggle.update(gamepad1.right_trigger >= TRIGGER_THRESHOLD);

        if(gamepad2.x) {
            gate.run(false);
        } else if(gamepad2.y) {
            gate.run(true);
        }

        intake.run(intakeState);
        uptoyou.run(feederState);
        launcher.run(launcherState);
        flowerBar.run(flowerBarState);

        if(autoAimState){
            turret.calculateTarget(follower.pose());
            turret.run(follower.pose());
        }

        if(gamepad1.aWasPressed()) {drive.resetHeading();}
    };


     private void updateTelemetry() {
        drive.getTelementry(telemetry);
        turret.getTelemetry(telemetry);
        telemetry.update();
    }
}
