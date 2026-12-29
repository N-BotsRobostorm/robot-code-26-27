package org.firstinspires.ftc.teamcode.util;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Turret;

@TeleOp(name = "TurretTunner")
public class TurretTuner extends LinearOpMode {

    Turret turret = new Turret();
    @Override
    public void runOpMode(){
        turret.init(hardwareMap);

        waitForStart();

        while(opModeIsActive()){
            turret.tune(-gamepad2.left_stick_x);
        }
    }
}
