package command;
import environment.Environment;
import exceptions.WeaponException;
import lifeform.LifeForm;
import weapon.Weapon;

public class PickupWeapon2 implements Command {
  Environment env;
  LifeForm lifeform;
  Weapon weapon;

  public PickupWeapon2(LifeForm l, Weapon w, Environment env) {
    this.env = env;
    lifeform = l;
    weapon = w;
  }


  @Override
  public void execute() throws WeaponException {
    if (weapon != null && lifeform.getWeapon() == null) { // Ensure second slot is empty
      if (lifeform.pickUpWeapon(weapon)) {
        lifeform.pickUpWeapon(weapon);
        // Remove weapon from the environment
        int row = lifeform.getRow();
        int col = lifeform.getCol();
        env.removeWeapon(weapon, row, col);

        // Notify observers to update GUI
        env.notifyObservers(row, col);
        System.out.println("Pickup successful. Weapon picked up in slot 2 from cell (" + row + ", " + col + ").");
      } else {
        System.out.println("Pickup failed. LifeForm couldn't pick up weapon.");
      }
    } else {
      System.out.println("Pickup failed. Second slot is already occupied or weapon is null.");
    }
  }
}
