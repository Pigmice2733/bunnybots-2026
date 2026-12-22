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

    /** Elevator motor */
    private SparkMax motor;
    /** Configuration object for the elevator motor */
    private SparkMaxConfig config;
    /** PID and FeedForward gain configuration object for the elevator motor. */
    private GainConfig gains;

    /** Limit switch at the bottom of the elevator */
    private DigitalInput limitSwitch;

    /** Target speed of the elevator motor */
    private double targetSpeed;

    /** Creates a new elevator object */
    public Elevator() {

        // SparkMax contructor
        motor = new SparkMax(CanConfig.ELEVATOR_ID, MotorType.kBrushless);

        // Set up the main configuration
        config = new SparkMaxConfig();
        config.inverted(false);
        config.idleMode(IdleMode.kBrake);

        // Apply the main configuration
        motor.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);

        // Set up and apply the PID and FeedForward configuration
        gains = ElevatorConfig.ELEVATOR_GAINS;
        gains.configSparkMax(motor, config);

        // Limit switch constructor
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

    /** If the limit switch on the elevator is active, sets speed to zero if it would otherwise be below that */
    private void updateSpeed() {
        if (getSwitch()) {
            if (targetSpeed < 0) {
                targetSpeed = 0;
            }
        }
    }
    
    /**
     * Sets the elevator motor target speed to the given value
     * 
     * @param speed Desired target speed of the elevator motor
     */
    public void setTargetSpeed(double speed) {
        targetSpeed = speed;
    }

    /** Checks if the elevator limit switch is active and sets the speed of the elevator motor to its target speed */
    public void setSpeed() {
        updateSpeed();
        motor.set(targetSpeed);
    }

    /** @return Whether the elevator limit switch is currently being pressed */
    public boolean getSwitch() {
        return !limitSwitch.get();
    }

    /** @return Velocity of the elevator motor in RPM */
    public double getSpeed() {
        return motor.getEncoder().getVelocity();
    }

}
