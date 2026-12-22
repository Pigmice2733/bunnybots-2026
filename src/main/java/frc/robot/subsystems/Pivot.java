package frc.robot.subsystems;


import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.CanConfig;

public class Pivot extends SubsystemBase {

    /** Pivot motor */
    private SparkMax motor;
    /** Target speed of the pivot motor */
    private double targetSpeed;

    /** Creates a new pivot object */
    public Pivot() {
        motor = new SparkMax(CanConfig.PIVOT_ID,MotorType.kBrushless);
    }

    @Override
    public void periodic(){
        setSpeed();
        updateEntries();
    }

    public void updateEntries() {
        Constants.sendNumberToElastic("Pivot Speed", motor.getEncoder().getVelocity(), 3);
    }

    /**
     * Sets the speed of the pivot motor to its target speed
     */
    public void setSpeed() {
        motor.set(targetSpeed);
    }

    /**
     * Sets the pivot motor target speed to the given value
     * 
     * @param speed Desired target speed of the pivot motor
     */
    public void setTargetSpeed(double speed) {
        targetSpeed = speed;
    }
}
