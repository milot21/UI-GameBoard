package weapon;

import exceptions.WeaponException;

/**
 * @author Milot Kajtazi
 * @implements Weapon
 */
public class ChainGun extends GenericWeapon {

  /**
   * no parameters
   * constructor
   */

  public ChainGun() {
    this.baseDamage = 15; //50
    this.maxRange = 60;
    this.maxAmmo = 40; //4
    this.currentAmmo = maxAmmo;
    this.rateOfFire = 4; //1
    this.shotsLeft = this.rateOfFire;
  }

  @Override
  public int fire(int distance) throws WeaponException {
    if (distance < 0) {
      throw new WeaponException("Weapon distance can't be negative.");
    }
    if (shotsLeft <= 0) {
      return 0;
    }
    shotsLeft--;
    if (distance > getMaxRange()) {
      currentAmmo--;
      return 0;
    }
    if (currentAmmo > 0 && distance <= getMaxRange()) {
      double damagefloat = (double) distance / getMaxRange();
      int damage = (int) (baseDamage * damagefloat);
      currentAmmo--;
      return Math.max(damage, 0);
    }
    return 0;
  }

  @Override
  public int fire(double distance) throws WeaponException {
    if (distance < 0) {
      throw new WeaponException("Weapon distance can't be negative.");
    }
    if (shotsLeft <= 0) {
      return 0;
    }
    if (distance > getMaxRange()) {
      currentAmmo--;
      shotsLeft--;
      return 0;
    }
    if (currentAmmo > 0 && distance <= getMaxRange()) {
      double damagefloat = (double) distance / getMaxRange();
      int damage = (int) (baseDamage * damagefloat);
      currentAmmo--;
      shotsLeft--;
      return Math.max(damage, 0);
    }
    return 0;
  }

  @Override
  public String toString() {
    return "ChainGun";
  }
}
