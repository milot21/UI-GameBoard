package weapon;

import exceptions.WeaponException;



public class PlasmaCannon extends GenericWeapon {
  /**
   * @author Milot Kajtazi
   */

  public PlasmaCannon() {
    this.baseDamage = 50;
    this.maxAmmo = 4;
    this.currentAmmo = maxAmmo;
    this.rateOfFire = 1;
    this.shotsLeft = rateOfFire;
    this.maxRange = 40;
  }
  /**
   * plasma cannon constructor, no param
   */

  @Override
  public int fire(int distance) throws WeaponException {
    if (distance < 0) {
      throw new WeaponException("Weapon distance can't be negative");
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
      double ammo = (double) currentAmmo / maxAmmo;
      int damage = (int) (baseDamage * ammo);
      currentAmmo--;
      return Math.max(damage, 0);
    }
    return 0;
  }

  @Override
  public int fire(double distance) throws WeaponException {
    return 0;
  }

  @Override
  public String toString() {
    return "PlasmaCannon";
  }

  public void setShotsLeft(int rate) {
    this.shotsLeft = rate;
  }
}
