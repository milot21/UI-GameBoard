package weapon;

import exceptions.WeaponException;

public class Pistol extends GenericWeapon {
  private int baseDamage;
  private int currentAmmo;
  private int maxAmmo;
  private int rateOfFire;

  /**
   * pistol constructor
   */
  public Pistol() {
    this.baseDamage = 10;
    this.maxAmmo = 10;
    this.currentAmmo = maxAmmo;
    this.rateOfFire = 2;
    this.shotsLeft = rateOfFire;
  }

  @Override
  public int fire(int distance) throws WeaponException {
    if (distance < 0) {
      throw new WeaponException("Distance can't be negative.");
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
      double damagefloat = (double) ((getMaxRange() - distance) + 10) / getMaxRange();
      int damage = (int) (baseDamage * damagefloat);
      currentAmmo--;
      shotsLeft--;
      return Math.max(damage, 0);
    }
    return 0;
  }

  @Override
  public int fire(double distance) throws WeaponException {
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
    return 50;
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
    return "Pistol";
  }

  @Override
  public void updateTime(int time) {
    this.shotsLeft = this.rateOfFire;
  }
}
