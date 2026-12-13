package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDCoefficients;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class Shooter {

    //dont change this unless you change the motor
    private static final double MAX_VELOCITY = 2350;

    //Allows to change current power

    //VERY IMPORTANTT THAT THIS IS 0.985, MAY CHANGE IN FUTURE
    private static final double DEFAULT_POWER = 0.9725;
    private static final double MIN_POWER = -1;
    private static final double MAX_POWER = 1;

    //Used for PIDF settings
    private static final double P = 4.2851;
    private static final double I = 0.0;
    private static final double D = 0.0;
    private static final double F = 168.09190;

    //Needs to be DcMotorEx for extra benefits
    private DcMotorEx motor;

    private double power = DEFAULT_POWER;

    //Sets the shooters mode and defines the hardwaremap
    public void init(HardwareMap hw) {
        motor = hw.get(DcMotorEx.class, "shooter");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        setPIDF();
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void run(boolean active) {
        if(active) {
            motor.setVelocity(power * MAX_VELOCITY);
        } else {
            motor.setPower(0);
        }
    }

    //Needed in case of jams
    public void reverse(){ motor.setPower(-1); }

    /** Nudge thae shooter power up (positive) or down (negative), clamped to [0, 1]. */
    public void adjustPower(double delta) {
        power = Math.max(MIN_POWER, Math.min(MAX_POWER, power + delta));
    }

    public void setPower(double percentage) {
        power = percentage;
    }

    public double getPowerPercent() {
        return power * 100;
    }

    public void setPIDF() {
        PIDFCoefficients motorpidf = new PIDFCoefficients(P,I,D,F);
        motor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, motorpidf);
    }


    public double printVelocity() {
        return motor.getVelocity();
    }

    public boolean atTragetVelocity(){
        double current_Velocity = power * MAX_VELOCITY;
        return Math.abs(motor.getVelocity() - current_Velocity) < 100;
    }
}
