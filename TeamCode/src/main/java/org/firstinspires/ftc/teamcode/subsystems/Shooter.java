package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {

    private static final double MAX_VELOCITY = 2350;

    private static final double DEFAULT_POWER = 0.57;
    private static final double MIN_POWER = -1;
    private static final double MAX_POWER = 1;

    private DcMotorEx motor;

    private double power = DEFAULT_POWER;

    public void init(HardwareMap hw) {
        motor = hw.get(DcMotorEx.class, "shooter");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void run(boolean active) {
        if(active) {
            motor.setVelocity(power * MAX_VELOCITY);
        } else {
            motor.setPower(0);
        }
    }

    public void reverse(){ motor.setPower(-1); }

    /** Nudge the shooter power up (positive) or down (negative), clamped to [0, 1]. */
    public void adjustPower(double delta) {
        power = Math.max(MIN_POWER, Math.min(MAX_POWER, power + delta));
    }

    public void setPower(double percentage) {
        power = percentage;
    }

    public double getPowerPercent() {
        return power * 100;
    }

    public double printVelocity() {
        return motor.getVelocity();
    }

    public boolean atTragetVelocity(){
        double current_Velocity = power * MAX_VELOCITY;
        return Math.abs(motor.getVelocity() - current_Velocity) < 75;
    }
}
