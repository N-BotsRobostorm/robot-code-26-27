package org.firstinspires.ftc.teamcode.tele;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.PedroDriveTrain;

@TeleOp(name = "driving test")
public class drivingTest extends LinearOpMode{

    PedroDriveTrain drive = new PedroDriveTrain();



    @Override
    public void runOpMode(){

        drive.init(hardwareMap, new Pose(0,0,0));

        waitForStart();

        while (opModeIsActive()) {
            drive.driveFieldRelative(-gamepad1.left_stick_x, -gamepad1.left_stick_y, -gamepad1.right_stick_x);

            if(gamepad1.startWasPressed()){
                drive.resetHeading();
            }
            drive.getTelementry(telemetry);
        }
    };
}
