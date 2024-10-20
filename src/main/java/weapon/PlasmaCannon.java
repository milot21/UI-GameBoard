package weapon;

import exceptions.WeaponException;



public class PlasmaCannon extends GenericWeapon {
  private int baseDamage;
  private int currentAmmo;
  private int maxAmmo;
  private int rateOfFire;
  /**
   * @author Milot Kajtazi
   */

  public PlasmaCannon() {
    this.baseDamage = 50;
    this.maxAmmo = 4;
    this.currentAmmo = maxAmmo;
    this.rateOfFire = 1;
    this.shotsLeft = rateOfFire;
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
    if (distance > getMaxRange()) {
      currentAmmo--;
      shotsLeft--;
      return 0;
    }
    if (currentAmmo > 0 && distance <= getMaxRange()) {
      double ammo = (double) currentAmmo / maxAmmo;
      int damage = (int) (baseDamage * ammo);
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
    return 40;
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
    return "PlasmaCannon";
  }


  @Override
  public void updateTime(int time) {
    this.shotsLeft = this.rateOfFire;
  }



}
