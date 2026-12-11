package frc.robot;
import java.lang.ModuleLayer.Controller;

//your imports should auto generate up here, if not try this:
//1. Make sure you have the library you need installed and listed in the 'vendordeps folder'
//2. Use quick fix to add the import
//3. Retype the class/object/variable that needs the import
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;


public class RobotContainer {
  public CommandXboxController controller = new CommandXboxController(1);
  public Shooter shooterSub = new Shooter();
  public RobotContainer() {
    configureBindings();
  }
  

  private void configureBindings() {
    controller.y().whileTrue(shooterSub.shoot(1));
  }
  
  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
