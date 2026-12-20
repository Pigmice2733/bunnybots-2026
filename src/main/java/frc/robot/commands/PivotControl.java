package frc.robot.commands;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Pivot;

public class PivotControl extends Command {
    private Pivot pivot;
    private DoubleSupplier speed;

    public PivotControl(Pivot pivot, DoubleSupplier joystickSpeed) {
        this.pivot = pivot;
        speed = joystickSpeed;

        addRequirements(pivot);
    }

    @Override
    public void execute() {
        pivot.setTargetSpeed(speed.getAsDouble());
    }

    @Override
    public void end(boolean interrupted) {
        pivot.setTargetSpeed(0);
    }

    @Override
    public boolean isFinished() {
        return false;
    }

}
