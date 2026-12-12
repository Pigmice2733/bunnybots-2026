package frc.robot.commands;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;

import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Drivetrain;

public class DriveJoysticks extends Command {
  private Drivetrain dvt;
  private DoubleSupplier x, y, r;
  private BooleanSupplier robotOriented;

  public DriveJoysticks(Drivetrain drivetrain, DoubleSupplier xSpeed, DoubleSupplier ySpeed, DoubleSupplier turnSpeed,
      BooleanSupplier robotOriented) {
    dvt = drivetrain;
    x = xSpeed;
    y = ySpeed;
    r = turnSpeed;
    this.robotOriented = robotOriented;
    
    addRequirements(drivetrain);
  }

  @Override
  public void execute() {
    if (robotOriented.getAsBoolean()) {
      dvt.drive(new ChassisSpeeds(x.getAsDouble(), y.getAsDouble(), r.getAsDouble()));
    } else {
      System.out.println("Driving; controller values at x = " + x.getAsDouble() + ", y = " + y.getAsDouble() + ", r = " + r.getAsDouble());
      dvt.driveFieldOriented(new ChassisSpeeds(x.getAsDouble(), y.getAsDouble(), r.getAsDouble()));
    }
  }
}