package command;

import weapon.Weapon;

public class ReloadCmd implements Command {
  Weapon weapon;
  public ReloadCmd(Weapon w) {
    weapon = w;
  }
  public void execute() {
    weapon.reload();
    System.out.println("Weapon:"+ weapon.toString()+"Reloaded,"+weapon.getCurrentAmmo()+"/"+weapon.getMaxAmmo());
  }
}
