package weapon;

import exceptions.AttachmentException;
import exceptions.WeaponException;

public class PowerBooster extends Attachment{
  public PowerBooster(Weapon baseWeapon) throws AttachmentException {
    this.base = baseWeapon;
  }

  public int fire(int distance) throws WeaponException{
    if (distance < 0) {
      throw new WeaponException("Weapon distance can't be negative");
    }
    if (getShotsLeft() <= 0) {
      return 0;
    }
    if (distance > getMaxRange()) {
      return 0;
    }
    int baseDamage = base.fire(distance);
    double newDamage = baseDamage * (1 +(getCurrentAmmo() / getMaxAmmo()));
    if(distance <= getMaxRange()) {
      return Double.valueOf(Math.floor(newDamage)).intValue();
    }
    return 0;
  }

  @Override
  public String toString() {
    return base.toString() + " +PowerBooster";
  }

  @Override
  public int getNumAttachments() {
    if (this.toString().contains(" +PowerBooster")) {
      return 1 + base.getNumAttachments();
    }
    return base.getNumAttachments();
  }
}
