package command;

import lifeform.LifeForm;

public class DropWeaponCmd implements Command {
  LifeForm lifeform;
  public DropWeaponCmd(LifeForm l) {
    lifeform = l;
  }
  public void execute() {
    lifeform.dropWeapon();
  }
}
