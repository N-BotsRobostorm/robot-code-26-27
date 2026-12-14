package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pedro.Constants;


public class PedroDriveTrain {

    private Follower follower;

    public void init(HardwareMap hw, Pose position) {
        follower = Constants.create(hw);
        follower.setPose(position);
    }

    public void driveFieldRelative(double x, double y, double rx) {

        DrivePowers powers = ManualDrive.fieldCentric(
                y,
                x,
                rx,
                follower.pose().heading()
        );

        follower.manual(powers);
        follower.update();
    }

    public void getTelementry(Telemetry t){
        Pose robotPose = follower.pose(); // returns a Pose object
        t.addData("Robot X", robotPose.x());
        t.addData("Robot Y", robotPose.y());
        t.addData("Robot Heading", Math.toDegrees(robotPose.heading()));
        // Math.toDegrees() is a built-in java method
    }

    public void resetHeading(){
        Pose curPose = follower.pose();

        follower.setPose(new Pose(curPose.x(), curPose.y(), 0));
    }
}
