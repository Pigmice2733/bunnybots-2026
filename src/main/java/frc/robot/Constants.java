// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.util.GainConfig;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {

  public static final double AXIS_THRESHOLD = 0.1;

  public static void sendNumberToElastic(String name, double num, double places) {
    double newNum = Math.round(num * Math.pow(10, places)) / Math.pow(10, places);
    SmartDashboard.putNumber(name, newNum);
  }

  public static void sendBooleanToElastic(String name, boolean val) {
    SmartDashboard.putBoolean(name, val);
  }

  public static final class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static final class DrivetrainConfig {
    public static final double MAX_DRIVE_SPEED = 10;
    public static final double MAX_TURN_SPEED = 2.0 * Math.PI; // rad/s

    public static final PIDController DRIVE_PID = new PIDController(3.5, 0, 1.3);
    public static final PIDController TURN_PID = new PIDController(3.5, 0, 0.1);

  }

  public static final class IntakeConfig {
    public static final double INTAKE_SPEED = 0.5;

    public static final double INTAKE_KP_STANDARD = 0;
    public static final double INTAKE_KI_STANDARD = 0;
    public static final double INTAKE_KD_STANDARD = 0;

    public static final double INTAKE_KP_STALL = 0;
    public static final double INTAKE_KI_STALL = 0;
    public static final double INTAKE_KD_STALL = 0;

    public static final GainConfig INTAKE_GAINS_STANDARD = new GainConfig("Intake - Standard", 
      INTAKE_KP_STANDARD, INTAKE_KI_STANDARD, INTAKE_KD_STANDARD);
      
    public static final GainConfig INTAKE_GAINS_STALL = new GainConfig("Intake - Stall", 
      INTAKE_KP_STALL, INTAKE_KI_STALL, INTAKE_KD_STALL);
  }

  public static final class ElevatorConfig {
    public static final double ELEVATOR_RISE_RATIO = .1;
    public static final double ELEVATOR_SET_ONE = 0;
    public static final double ELEVATOR_SET_TWO = 0;
    public static final double ELEVATOR_SET_THREE = 0;

    public static final double ELEVATOR_KP = 0.5;
    public static final double ELEVATOR_KI = 0;
    public static final double ELEVATOR_KD = 0;
    public static final double ELEVATOR_KG = 0;

    public static final GainConfig ELEVATOR_GAINS = new GainConfig("Elevator", 
      ELEVATOR_KP, ELEVATOR_KI, ELEVATOR_KD, 0, 0, 0, ELEVATOR_KG);

    public static final int LIMIT_SWITCH_CHANNEL = 0;

    public static final double ELEVATOR_SPEED_COEFFICIENT = 2;
  }

  public static final class CanConfig {
    public static final int INTAKE_ID = 23;
    public static final int PIVOT_ID = 21;
    public static final int ELEVATOR_ID = 20;
  }

  public static final class PivotConfig {
    public static final double PIVOT_SPEED_COEFFICIENT = 2;
  }

}
