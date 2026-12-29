
package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Gate {
    private Servo servo;

    public void init(HardwareMap hw) { servo = hw.get(Servo.class, "gate");}

    //Either sets the flower bar to its high position or its low position
    public void run(boolean active){servo.setPosition(active ? 0.50 : 0.15);}
}
