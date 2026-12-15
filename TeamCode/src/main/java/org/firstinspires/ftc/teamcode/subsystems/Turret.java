package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class Turret {

    private DcMotorEx motor;

    final double TICKS_PER_DEGREE = (1425.1 * 2.75) / 360;
    final double MAX_TURRET_DEGREE = 200.0;
    double robotHeading;

    double targetX = 58;
    double targetY;

    public void init(HardwareMap hw){
        //We Define our motor, Clear any memory of previous pos and then set the mode
        motor = hw.get(DcMotorEx.class, "turretMotor");
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setTargetPosition(0);
        motor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public void run(Pose curPose){
        robotHeading = Math.toDegrees(curPose.heading());

        double dX = targetX - curPose.x();
        double dY = targetY - curPose.y();

        double worldDegrees = Math.toDegrees(Math.atan2(dY, dX));
        double relDegrees = AngleUnit.normalizeDegrees(worldDegrees - robotHeading);
        double clampedDegrees = Range.clip(relDegrees, -MAX_TURRET_DEGREE, MAX_TURRET_DEGREE);

        int targetTicks = (int) Math.round(clampedDegrees * TICKS_PER_DEGREE);
        motor.setTargetPosition(targetTicks);
        motor.setPower(0.8);
    }

    public void calculateTarget(Pose curPose){
        if(curPose.x() > 70.0) {
            targetY = 80;
        } else {
            targetY = 60;
        }
    }

    public void getTelemetry(Telemetry t){
        t.addData("Turret Current Heading ", robotHeading);
        t.addData("Current TargetY ", targetY);
    }
}
