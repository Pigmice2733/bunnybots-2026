// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.commands.DriveJoysticks;
import frc.robot.commands.DriveToPose;
import frc.robot.commands.ElevatorControl;
import frc.robot.subsystems.*;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Transform2d;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {

  private Drivetrain drivetrain;
  private Elevator elevator;
  private Intake intake;
  // private Pivot pivot;

  private final CommandXboxController driver;
  private final CommandXboxController operator;
  private final Controls controls;

  private boolean robotOriented;

  private SendableChooser<Command> autoChooser;

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    drivetrain = new Drivetrain();
    elevator = new Elevator();
    intake = new Intake();
    // pivot = new Pivot();

    driver = new CommandXboxController(0);
    operator = new CommandXboxController(1);
    controls = new Controls(driver, operator);

    robotOriented = false;

    autoChooser = new SendableChooser<Command>();

    configureBindings();
    configureDefaultCommands();
    buildAutoChooser();
  }

    public void configureDefaultCommands() {
        drivetrain.setDefaultCommand(new DriveJoysticks(
                drivetrain,
                controls::getDriveSpeedX,
                controls::getDriveSpeedY,
                controls::getTurnSpeed,
                () -> robotOriented));
        
        elevator.setDefaultCommand(new ElevatorControl(elevator, controls::getElevatorSpeed));
        // pivot.setDefaultCommand(new PivotControl(pivot, controls::getPivotSpeed));
    }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
   * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  private void configureBindings() {
    // DRIVER
    driver.a().onTrue(new InstantCommand(() -> drivetrain.zeroGyroWithAlliance()));

    // OPERATOR
    operator.y().onTrue(new InstantCommand(() -> intake.toggle()));
    operator.b().onTrue(new InstantCommand(() -> intake.intake()));
    operator.a().onTrue(new InstantCommand(() -> intake.outtake()));
    operator.x().onTrue(intake.jostle());
  }

  private void buildAutoChooser() {

    autoChooser.setDefaultOption("None", Commands.none());
    autoChooser.addOption("Drive Forward",
      new DriveToPose(drivetrain, new Transform2d(6.5, 0, new Rotation2d(0))));

    SmartDashboard.putData("Auto Chooser", autoChooser);

  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    return autoChooser.getSelected();
  }
}
