package frc.robot.commands;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Elevator;

public class ElevatorControl extends Command {
    
    private Elevator elevator;
    private DoubleSupplier speed;

    public ElevatorControl(Elevator elevator, DoubleSupplier joystickSpeed) {
        this.elevator = elevator;
        speed = joystickSpeed;

        addRequirements(elevator);
    }

    @Override
    public void execute() {
        elevator.setTargetSpeed(speed.getAsDouble());
    }

    @Override
    public void end(boolean interrupted) {
        elevator.setTargetSpeed(0);
    }

    @Override
    public boolean isFinished() {
        return false;
    }

}
