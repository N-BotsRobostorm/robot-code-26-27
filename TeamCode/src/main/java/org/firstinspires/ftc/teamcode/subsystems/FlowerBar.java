package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class FlowerBar {
    private Servo servo;

    public void init(HardwareMap hw) { servo = hw.get(Servo.class, "flowerBar");}

    //Either sets the flower bar to its high position or its low position
    public void run(boolean active){servo.setPosition(active ? 0.75 : 0.15);}
}
