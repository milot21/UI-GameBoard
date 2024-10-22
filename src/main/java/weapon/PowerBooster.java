package weapon;

import exceptions.AttachmentException;
import exceptions.WeaponException;

public class PowerBooster extends Attachment {

  /**
   * Assigns weapon and will throw attachment axception if too many attchments
   * @param baseWeapon
   * @throws AttachmentException
   */
  public PowerBooster(Weapon baseWeapon) throws AttachmentException {
    super(baseWeapon);
    if (baseWeapon.getNumAttachments() < 2) {
      base = baseWeapon;
    } else {
      throw new AttachmentException("Too many attachments");
    }
  }

  /**
   * Calculates the amount of damage done
   * @param distance
   * @return
   * @throws WeaponException
   */
  public int fire(int distance) throws WeaponException {
    if (distance < 0) {
      throw new WeaponException("Weapon distance can't be negative");
    }
    if (getShotsLeft() <= 0) {
      return 0;
    }
    if (distance > getMaxRange()) {
      base.fire(distance);
      return 0;
    }

    if (distance <= getMaxRange()) {
      double baseDamage = base.fire(distance);
      double curr = base.getCurrentAmmo() + 1;
      double max = base.getMaxAmmo();
      double cm = (curr / max);
      double moreDamage = baseDamage * (1 + cm);
      return Double.valueOf(Math.floor(moreDamage)).intValue();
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
