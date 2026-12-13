package org.firstinspires.ftc.teamcode;


import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Feeder;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.FlowerBar;

@Autonomous(name = "AutoPath", group = "Autonomous", preselectTeleOp = "mainEntryPoint")
public class pathingTest extends LinearOpMode {

    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(61.3767, 8.9108, 270);
    private final Pose point1 = poseFactory.of(60.8638, 21.5943, 134);
    private final Pose point2 = poseFactory.of(12.5875, 47.3733, -179.2591);
    private final Pose point2Control1 = poseFactory.of(35.9157, 47.675, 0);
    private final Pose point3Start = poseFactory.of(12.5875, 47.3733, 178);
    private final Pose point3 = poseFactory.of(67.0727, 8.8979, -90);
    private final Pose point4 = poseFactory.of(12.0786, 91.7837, -86.6696);
    private final Pose point4Control1 = poseFactory.of(65.9579, 52.495, 0);
    private final Pose point4Control2 = poseFactory.of(16.6757, 12.7855, 0);

    //define modules

    private final Shooter shooter = new Shooter();
    private final Intake intake = new Intake();
    private final Feeder uptoyou = new Feeder();

    private final FlowerBar flowerbar = new FlowerBar();



    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                instant(() -> shooter.run(true)),
                //waitUntil(shooter::atTragetVelocity),
                waitMs(5000),
                instant(() -> uptoyou.run(true)),
                waitMs(110),
                instant(() -> intake.run(true)),
                waitMs(7500),
                follow(follower, path1()),
                instant(() -> {
                    flowerbar.run(true);
                    uptoyou.run(false);
                }),
                follow(follower, path2()),
                waitMs(2000),
                instant(() -> flowerbar.run(false)),
                follow(follower, path3()),
                instant(() -> {
                    uptoyou.run(true);
                }),
                waitMs(4000),
                follow(follower, path4()),


                instant(() -> {
                    follower.stop();
                    uptoyou.run(false);
                    shooter.run(false);
                    intake.run(false);
                })
        );
    }

    @Override
    public void runOpMode() {

        //init hardware
        shooter.init(hardwareMap);
        uptoyou.init(hardwareMap);
        intake.init(hardwareMap);
        flowerbar.init(hardwareMap);

        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path path1() {
        return Paths.line(start, point1).linear(start, point1);
    }

    public Path path2() {
        return Paths.curve(point1, point2Control1, point2).tangent();
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.curve(point3, point4Control1, point4Control2, point4).reverseTangent();
    }

}
