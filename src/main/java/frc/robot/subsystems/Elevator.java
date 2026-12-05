package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.CanConfig;
import frc.robot.Constants.ElevatorConfig;
import frc.robot.util.GainConfig;

public class Elevator extends SubsystemBase{

    private TalonFX motor;
    private TalonFXConfiguration config;
    private GainConfig gains;

    double targetPosition;
    double speed;
    double currentHeight = 0;

    PositionVoltage positionRequest;

    public Elevator() {

        motor = new TalonFX(CanConfig.Elevator_ID);

        config = new TalonFXConfiguration();
        config.MotorOutput.NeutralMode = NeutralModeValue.Brake;

        gains = ElevatorConfig.ELEVATOR_GAINS;
        gains.configTalonFXSlot0(motor, config);

        positionRequest = new PositionVoltage(0);
        
    }

    @Override
    public void periodic() {
        updateEntries();
        setHeight();
    }

    public void setHeight() {
        motor.setControl(positionRequest.withPosition(calculateRotations(targetPosition)));
    }

    public void setTargetHeight(double targetHeight) {
        targetPosition = targetHeight;
    }

    private double calculateRotations(double height) {
        return height/Constants.ElevatorConfig.ELEVATOR_RISE_RATIO;
    }

    private void updateEntries() {
        Constants.sendNumberToElastic("Elevator Speed", motor.getVelocity().getValueAsDouble(), 3);
    }
}
