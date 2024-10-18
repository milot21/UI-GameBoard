package weapon;

import exceptions.RecoveryRateException;

/**
 * @author Milot Kajtazi
 * @implements Weapon
 */
public class ChainGun extends GenericWeapon {
  private int baseDamage;
  private int currentAmmo;
  private int maxAmmo;
  private int rateOfFire;

  /**
   * no parameters
   * constructor
   */

  public ChainGun() {
    this.baseDamage = 50;
    this.maxAmmo = 4;
    this.currentAmmo = maxAmmo;
    this.rateOfFire = 1;
    shotsLeft = rateOfFire;
  }

  @Override
  public int fire(int distance) throws WeaponException {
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
  public int getBaseDamage() {
    return baseDamage;
  }

  @Override
  public int getCurrentAmmo() {
    return currentAmmo;
  }

  @Override
  public int getMaxAmmo() {
    return maxAmmo;
  }

  @Override
  public int getMaxRange() {
    return 60;
  }

  @Override
  public int getNumAttachments() {
    return 0;
  }

  @Override
  public int getRateOfFire() {
    return rateOfFire;
  }

  @Override
  public int getShotsLeft() {
    return shotsLeft;
  }

  @Override
  public void reload() {
    currentAmmo = maxAmmo;
  }

  @Override
  public String toString() {
    return "The ChainGun base damage: " + baseDamage + ",Ammo: " + currentAmmo + "/" + maxAmmo;
  }

  @Override
  public void updateTime(int time) {}
}
