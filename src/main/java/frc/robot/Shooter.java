package frc.robot;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {
  /** Creates a new Shooter. */
  public TalonFX shooterMotor = new TalonFX(0);

  public Shooter() {
    setDefaultCommand(run(()->{
      shooterMotor.set(0);
      shooterMotor.setNeutralMode(NeutralModeValue.Brake);
    }));
  }


public Command shoot(double speed) {
  return run(()->{
    shooterMotor.set(1);
  });
}

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
