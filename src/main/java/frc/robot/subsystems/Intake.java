package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import frc.robot.Constants;
import frc.robot.Constants.CanConfig;
import frc.robot.Constants.IntakeConfig;
import frc.robot.util.GainConfig;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {

    /** Intake motor */
    private SparkMax motor;
    /** Configuration object for the intake motor */
    private SparkMaxConfig config;

    /** Default PID and FeedForward gains for the intake motor */
    private GainConfig standardGains;
    /** PID and FeedFoward gains while the intake motor is holding on to a cone */
    private GainConfig stallGains;

    /** Target speed of the intake motor */
    private double targetSpeed;
    /** Whether the intake intended to be actively running */
    private boolean on;

    /** Creates a new intake object */
    public Intake() {

        // SparkMax constructor
        motor = new SparkMax(CanConfig.INTAKE_ID, MotorType.kBrushless);

        // Set up the main configuration
        config = new SparkMaxConfig();
        config.inverted(false);
        config.idleMode(IdleMode.kBrake);

        // Apply the main configuration
        motor.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);

        // Define the gains settings
        standardGains = IntakeConfig.INTAKE_GAINS_STANDARD;
        stallGains = IntakeConfig.INTAKE_GAINS_STALL;

    }

    @Override
    public void periodic() {
        updatePID();
        setSpeed();
        updateEntries();
    }

    private void updateEntries() {
        Constants.sendNumberToElastic("Intake RPM", motor.getEncoder().getVelocity(), 2);
        Constants.sendNumberToElastic("Intake Target Speed", targetSpeed, 3);
        Constants.sendNumberToElastic("Intake Current Ouput", motor.getOutputCurrent(), 2);
        SmartDashboard.putBoolean("Intake On", on);
    }

    /**
     * Checks the output current of the intake motor and determines based on that 
     * whether the robot is actively holding a cone. If it is, PID is switched to a new value
     */
    private void updatePID() {
        if (motor.getOutputCurrent() > 20 || motor.getOutputCurrent() < 5) {
            standardGains.configSparkMax(motor);
        } else {
            stallGains.configSparkMax(motor);
        }
    }

    /** 
     * Sets the speed of the intake motor to the target speed. 
     * Doesn't do anything if the intake is not toggled on
     */
    private void setSpeed() {
        if (DriverStation.isDisabled())
            stop();
        if (on)
            motor.set(targetSpeed);
        if (!on)
            stop();
    }

    /** Sets the speed of the intake motor to 0 */
    public void stop() {
        targetSpeed = 0;
        on = false;
        motor.stopMotor();
    }

    /**
     * Sets the target speed of the intake motor to a given value
     * 
     * @param speed Desired target speed of the intake motor
     */
    public void set(double speed) {
        targetSpeed = speed;
    }

    /**
     * Toggles the intake motor on or off. If previously not moving, the motor will begin to move. 
     * If previously moving, the motor will cease to move.
     */
    public void toggle() {
        if (targetSpeed == 0) {
            on = true;
            targetSpeed = IntakeConfig.INTAKE_SPEED;
        } else {
            on = false;
            targetSpeed = 0;
        }
    }

    /**
     * Sets the target speed of the intake motor to the absolute value of its previous value 
     * (turns target speed positive)
     */
    public void intake() {
        targetSpeed = Math.abs(targetSpeed);
    }

    /**
     * Sets the target speed of the intake motor to the negative absolute value of its previous value 
     * (turns target speed negative)
     */
    public void outtake() {
        targetSpeed = -Math.abs(targetSpeed);
    }

    /**
     * Runs the intake motor in reverse for 1/8th of a second before running it forward again.
     * <p> NOTE: Does nothing if the intake motor isn't already running
     * 
     */
    public Command jostle() {
        return runOnce(() -> outtake())
            .andThen(Commands.waitSeconds(0.125))
            .finallyDo(() -> intake());
    }

    /**
     * Schedules the {@link Intake#toggle()} function
     */
    public Command toggleCommand() {
        return runOnce(() -> toggle());
    }
}
