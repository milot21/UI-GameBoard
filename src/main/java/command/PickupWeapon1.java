package command;

import environment.Environment;
import gui.GameGUI;
import lifeform.LifeForm;
import weapon.Weapon;

public class PickupWeapon1 implements Command {

  Environment env;
  LifeForm lifeform;
  Weapon weapon;
  public PickupWeapon1(LifeForm l, Weapon w,Environment env) {
    this.env = env;
    lifeform = l;
    weapon = w;
  }
  @Override
  public void execute() {
    if (weapon != null && lifeform.getWeapon() == null) {
      if (lifeform.pickUpWeapon(weapon)) {
        lifeform.pickUpWeapon(weapon);
        // Remove weapon from the environment
        int row = lifeform.getRow();
        int col = lifeform.getCol();
        env.removeWeapon(weapon, row, col);

        // Notify observers to update gui
        env.notifyObservers(row, col);
      }
      System.out.println(lifeform.getName() + " picked up Weapon 1.");
    } else {
      System.out.println("Weapon 1 could not be picked up.");
    }
  }
}
