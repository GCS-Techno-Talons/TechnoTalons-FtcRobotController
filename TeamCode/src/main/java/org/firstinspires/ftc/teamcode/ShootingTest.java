package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(name = "Shooting Test", group = "WestonBot")
public class ShootingTest extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        DcMotor nectarFlywheel = hardwareMap.dcMotor.get("nectarFlywheel");
        DcMotor pollenFlywheel = hardwareMap.dcMotor.get("pollenFlywheel");

        waitForStart();

        if (isStopRequested()) return;


        while (opModeIsActive()) {
            nectarFlywheel.setPower(gamepad1.a? 1 : 0);
            pollenFlywheel.setPower(gamepad1.b? 1: 0);
        }
    }
}