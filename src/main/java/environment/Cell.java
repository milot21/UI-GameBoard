package environment;

import lifeform.LifeForm;
import weapon.Weapon;

import java.util.List;
import java.util.ArrayList;


/**
 * A Cell that can hold a LifeForm
 */
public class Cell {
  LifeForm entity;
  int count;
  List<Weapon> myWeapon;


  public Cell() {
    myWeapon = new ArrayList<>(2);
  }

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

  /**
   * If weapon 1 and 2 are empty
   *
   * @param weapon
   * @return
   */
  public boolean addWeapon(Weapon weapon) {

    if (myWeapon.size() < 2 && !myWeapon.contains(weapon)) {
      myWeapon.add(weapon);
      count++;
      return true;
    }
    return false;
  }

  /**
   * Removes a weapon
   * @param weapon
   * @return
   */
  public Weapon removeWeapon(Weapon weapon) {
    if (myWeapon.contains(weapon)) {
      myWeapon.remove(weapon);
      count--;
      return weapon;

    }
    return null;
  }

  public Weapon getWeapon1() {
    if (myWeapon.size() >= 1) {
      return myWeapon.get(0);
    } else {
      return null;
    }
  }

  public Weapon getWeapon2() {
    if (myWeapon.size() >= 2) {
      return myWeapon.get(1);
    } else {
      return null;
    }
  }

  public int getWeaponsCount() {
    return count;
  }
}
