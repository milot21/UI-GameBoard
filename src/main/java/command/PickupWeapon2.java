package command;

import lifeform.LifeForm;
import weapon.Weapon;

public class PickupWeapon2 implements Command {
  LifeForm lifeform;
  Weapon weapon;
  public PickupWeapon2(LifeForm l, Weapon w) {
    lifeform = l;
    weapon = w;
  }
  public void execute() {
    lifeform.pickUpWeapon(weapon);
  }
}
