package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.CanConfig;
import frc.robot.Constants.ElevatorConfig;
import frc.robot.util.GainConfig;

public class Elevator extends SubsystemBase{

    private SparkMax motor;
    private SparkMaxConfig config;
    private GainConfig gains;

    private DigitalInput limitSwitch;

    private double targetSpeed;

    public Elevator() {

        motor = new SparkMax(CanConfig.ELEVATOR_ID, MotorType.kBrushless);

        config = new SparkMaxConfig();
        config.inverted(false);
        config.idleMode(IdleMode.kBrake);
        
        motor.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);

        gains = ElevatorConfig.ELEVATOR_GAINS;
        gains.configSparkMax(motor, config);

        limitSwitch = new DigitalInput(ElevatorConfig.LIMIT_SWITCH_CHANNEL);
        
    }

    @Override
    public void periodic() {
        updateEntries();
        setSpeed();
    }

    private void updateEntries() {
        Constants.sendNumberToElastic("Elevator Speed", getSpeed(), 3);
        Constants.sendNumberToElastic("Elevator Target Speed", targetSpeed, 3);

        Constants.sendBooleanToElastic("Elevator Limit Switch", getSwitch());
    }

    private void updateSpeed() {
        if (getSwitch()) {
            if (targetSpeed < 0) {
                targetSpeed = 0;
            }
        }
    }
    
    public void setTargetSpeed(double speed) {
        targetSpeed = speed;
    }

    public void setSpeed() {
        updateSpeed();
        motor.set(targetSpeed);
    }

    public boolean getSwitch() {
        return !limitSwitch.get();
    }

    public double getSpeed() {
        return motor.getEncoder().getVelocity();
    }

}
