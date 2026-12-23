package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

/** Continuous servo that feeds game pieces into the shooter ("uptoyou"). */
public class Feeder {

    private DcMotor motor;

    public void init(HardwareMap hw) {
        motor = hw.get(DcMotor.class, "uptoyou");
    }

    public void run(boolean active) {
        motor.setPower(active ? 1 : 0);
    }

    public void reverse() {
        motor.setPower(-1);
    }
}
