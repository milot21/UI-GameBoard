package weapon;

import exceptions.WeaponException;

public abstract class MockWeapon extends GenericWeapon {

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
}
