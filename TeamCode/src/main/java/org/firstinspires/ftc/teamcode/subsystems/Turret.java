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

    //This Creates a triangle with the base of dY and the height of dX, Those to variables
    //are then put into a function that uses arcTangent to simulate the angle between dY and the
    //hypotenuse. That angle is the angle we need to look at.
    public void run(Pose curPose){
        robotHeading = Math.toDegrees(curPose.heading());

        //Needed to create the Base and Height of the triangle
        double dX = targetX - curPose.x();
        double dY = targetY - curPose.y();

        //Needed to calculate the angle
        double worldDegrees = Math.toDegrees(Math.atan2(dY, dX));

        //needed so we don't accidentally snap all our wires due to an overturn
        double relDegrees = AngleUnit.normalizeDegrees(worldDegrees - robotHeading);
        double clampedDegrees = Range.clip(relDegrees, -MAX_TURRET_DEGREE, MAX_TURRET_DEGREE);

        int targetTicks = (int) Math.round(clampedDegrees * TICKS_PER_DEGREE);
        motor.setTargetPosition(targetTicks);
        motor.setPower(0.8);
    }





    public void tune(double stickInput) {
        if (motor.getMode() != DcMotor.RunMode.RUN_USING_ENCODER) {
            motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
        double maxVelocity = 300.0; // ticks per second
        motor.setVelocity(stickInput * maxVelocity);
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
