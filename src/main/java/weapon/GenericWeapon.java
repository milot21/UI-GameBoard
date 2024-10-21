package weapon;

import exceptions.AttachmentException;
import exceptions.WeaponException;

/**
 * @author Cameron
 */

public abstract class GenericWeapon implements Weapon {
  protected int baseDamage;
  protected int currentAmmo;
  protected int maxAmmo;
  protected int maxRange;
  protected int rateOfFire;
  protected int shotsLeft;

  /**
   * Constructor
   */
  public GenericWeapon() {}

  public abstract int fire(int distance) throws WeaponException;

  public abstract int fire(double distance) throws WeaponException;

  public int getBaseDamage() {
    return baseDamage;
  }

  public int getCurrentAmmo() {
    return currentAmmo;
  }

  public int getMaxAmmo() {
    return maxAmmo;
  }

  public int getMaxRange() {
    return maxRange;
  }

  public int getNumAttachments() throws AttachmentException {
    return 0;
  }

  public int getRateOfFire() {
    return rateOfFire;
  }

  public int getShotsLeft() {
    return shotsLeft;
  }

  public void reload() {
    currentAmmo = maxAmmo;
  }

  public abstract String toString();

  public void updateTime(int time) {
    this.shotsLeft = this.rateOfFire;
  }
}
