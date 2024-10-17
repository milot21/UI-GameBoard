package weapon;


/**
 * @author milot
 */

public class Pistol implements Weapon {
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
    return currentAmmo;
  }

  @Override
  public void reload() {
    currentAmmo = maxAmmo;

  }

  @Override
  public String toString() {
    return "The Pistol base damage: " + baseDamage + ",Ammo: " + currentAmmo + "/" + maxAmmo;
  }

  @Override
  public void updateTime(int time) {

  }
}
