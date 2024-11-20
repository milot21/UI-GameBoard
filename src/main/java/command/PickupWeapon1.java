package command;

import lifeform.LifeForm;
import weapon.Weapon;

public class PickupWeapon1 implements Command {
  LifeForm lifeform;
  Weapon weapon;
  public PickupWeapon1(LifeForm l, Weapon w) {
    lifeform = l;
    weapon = w;
  }
  public void execute() {
    lifeform.pickUpWeapon(weapon);
  }
}
