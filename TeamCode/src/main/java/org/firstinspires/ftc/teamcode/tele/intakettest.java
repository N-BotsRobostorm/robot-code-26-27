package org.firstinspires.ftc.teamcode.tele;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "intake Test")
public class intakettest extends LinearOpMode {
    public Intake intake = new Intake();

    @Override
    public void runOpMode(){
        intake.init(hardwareMap);

        waitForStart();
        while (opModeIsActive()) {
            intake.run(true);
        }
    }
}
