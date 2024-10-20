package weapon;

import exceptions.WeaponException;

/**
 * @author Cameron
 */

public class MockWeapon extends GenericWeapon {

  /**
   * constructor
   */
  public MockWeapon() {
    this.baseDamage = 10;
    this.maxAmmo = 10;
    this.currentAmmo = maxAmmo;
    this.rateOfFire = 2;
    this.maxRange = 10;
    this.shotsLeft = 3;
  }

  @Override
  public int fire(int distance) throws WeaponException {
    if (distance < 0) {
      throw new WeaponException("Distance can't be negative.");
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
      currentAmmo--;

      double damagefloat = (double) ((getMaxRange() - distance) + 10) / getMaxRange();
      int damage = (int) (baseDamage * damagefloat);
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
    return "MockWeapon";
  }

  public void setCurrentAmmo(int ammo) {
    this.currentAmmo = ammo;
  }
}
