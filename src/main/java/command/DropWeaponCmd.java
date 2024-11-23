package command;

import environment.Environment;
import lifeform.LifeForm;
import weapon.Weapon;

public class DropWeaponCmd implements Command {
  Environment env;
  LifeForm lifeform;
  public DropWeaponCmd(LifeForm l, Environment e) {
    lifeform = l; env = e;
  }
  public void execute() {
    Weapon droppedWeapon = lifeform.dropWeapon(env);
    if (droppedWeapon != null) {
      // Notify observers to update the GUI
      env.notifyObservers(lifeform.getRow(), lifeform.getCol());
    }
  }
}
