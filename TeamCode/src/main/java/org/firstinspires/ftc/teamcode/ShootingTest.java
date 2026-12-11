package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.utilities.input.Controller;

@TeleOp(name = "Shooting Test", group = "WestonBot")
public class ShootingTest extends LinearOpMode {
    Controller controller = new Controller();

    private int flywheel_target_speed = 1350;
    private int flywheel_target_increment = 50;

    @Override
    public void runOpMode() throws InterruptedException {
        DcMotorEx nectarFlywheel = hardwareMap.get(DcMotorEx.class, "nectarFlywheel");
        DcMotorEx pollenFlywheel = hardwareMap.get(DcMotorEx.class, "pollenFlywheel");

        nectarFlywheel.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        pollenFlywheel.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        nectarFlywheel.setDirection(DcMotorSimple.Direction.REVERSE);
        pollenFlywheel.setDirection(DcMotorSimple.Direction.REVERSE);

        controller.addTrigger(() -> gamepad1.dpad_up)
                        .onRisingEdge(() -> flywheel_target_speed += flywheel_target_increment);
        controller.addTrigger(() -> gamepad1.dpad_down)
                        .onRisingEdge(() -> flywheel_target_speed -= flywheel_target_increment);
        controller.addTrigger(() -> gamepad1.dpad_left)
                        .onRisingEdge(() -> flywheel_target_increment -= 1);
        controller.addTrigger(() -> gamepad1.dpad_right)
                        .onRisingEdge(() -> flywheel_target_increment += 1);


        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {
            controller.update();
            if (gamepad1.a) {
                nectarFlywheel.setVelocity(flywheel_target_speed);
            } else {
                nectarFlywheel.setVelocity(0);
            }
            if (gamepad1.b) {
                pollenFlywheel.setVelocity(flywheel_target_speed);
            } else {
                pollenFlywheel.setVelocity(0);
            }

        }
    }
}