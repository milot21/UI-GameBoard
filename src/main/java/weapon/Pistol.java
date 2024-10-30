package weapon;

import exceptions.WeaponException;

public class Pistol extends GenericWeapon {

  /**
   * pistol constructor
   */
  public Pistol() {
    this.baseDamage = 10;
    this.maxAmmo = 10;
    this.currentAmmo = maxAmmo;
    this.rateOfFire = 2;
    this.shotsLeft = rateOfFire;
    this.maxRange = 50;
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
      double damagefloat = (double)(this.getMaxRange() - distance + 10)
              / (double)this.getMaxRange();
      int damage = (int)((double)this.baseDamage * damagefloat);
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
    return "Pistol";
  }
}
