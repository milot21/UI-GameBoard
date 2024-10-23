package weapon;

import exceptions.AttachmentException;
import exceptions.WeaponException;

public class Stabilizer extends Attachment {

  /**
   * assigns weapon
   * @param baseWeapon
   * @throws AttachmentException
   */
  public Stabilizer(Weapon baseWeapon) throws AttachmentException {
    super(baseWeapon);
    if (baseWeapon.getNumAttachments() < 2) {
      base = baseWeapon;
    } else {
      throw new AttachmentException("Too many attachments");
    }
  }

  @Override
  public int fire(int distance) throws WeaponException {

    int baseDamage = base.fire(distance);
    double newDamage = baseDamage * 1.25;

    if (getCurrentAmmo() == 0) {
      base.reload();
    }
    return Double.valueOf(Math.floor(newDamage)).intValue();


  }

  @Override
  public String toString() {
    return base.toString() + " +Stabilizer";
  }

  @Override
  public int getNumAttachments() {
    if (this.toString().contains(" +Stabilizer")) {
      return 1 + base.getNumAttachments();
    }
    return base.getNumAttachments();
  }

}

