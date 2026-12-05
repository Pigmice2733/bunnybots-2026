package frc.robot.subsystems;


import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.CanConfig;

public class Pivot extends SubsystemBase {
    private SparkMax motor;
    // private TODO add limit switch
    private double targetSpeed;
    private boolean on;

    public Pivot() {
        motor = new SparkMax(CanConfig.PIVOT_ID,MotorType.kBrushless);
    }

    @Override
    public void periodic(){
        setSpeed();
        // if (limit switch) stop();
    }

    public void setSpeed() {
        if (DriverStation.isDisabled())
            stop();
        if (on)
            motor.set(targetSpeed);
        if (!on)
            stop();
    }

    public void stop() {
        targetSpeed = 0;
        on = false;
        motor.stopMotor();
    }

    public void start() {
        on = true;
        setSpeed();
    }

    public void intakeDown() {
        targetSpeed = Math.abs(targetSpeed);
        start();
    }

    public void intakeUp() {
        targetSpeed = -Math.abs(targetSpeed);
        start();
    }

    public Command piviotIntakeDown() {
        return runOnce(this::intakeDown);
    }

    public Command piviotIntakeUp() {
        return runOnce(this::intakeUp);
    }

    public Command piviotIntakeDown(double speed) {
        return runOnce(() -> {this.targetSpeed = speed;})
            .andThen(this::intakeDown);
    }

    public Command piviotIntakeUp(double speed) {
        return runOnce(() -> {this.targetSpeed = speed;})
            .andThen(this::intakeUp);
    }
}
