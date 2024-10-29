package environment;

import lifeform.LifeForm;
import weapon.Weapon;

/**
 * A Cell that can hold a LifeForm
 */
public class Cell {
  LifeForm entity;

  /**
   * @return the LifeForm in this Cell.
   */
  public LifeForm getLifeForm() {
    return entity;
  }

  /**
   * Tries to add the LifeForm to the Cell. Will not add if a
   * LifeForm is already present.
   *
   * @param entity the lifeform held in the cell
   * @return true if the LifeForm was added to the Cell, false otherwise.
   */
  public boolean addLifeForm(LifeForm entity) {
    if (this.entity == null) {
      this.entity = entity;
      return true;
    } else {
      return false;
    }
  }

  public void removeLifeForm() {
    this.entity = null;
  }

  public boolean addWeapon(Weapon weapon) {
    return false;
  }

  public Weapon removeWeapon(Weapon weapon) {
    return null;
  }

  public Weapon getWeapon1() {
    return null;
  }

  public Weapon getWeapon2() {
    return null;
  }

  public int getWeaponsCount() {
    return 0;
  }
}
