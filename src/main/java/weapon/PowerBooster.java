package weapon;

import exceptions.AttachmentException;
import exceptions.WeaponException;

public class PowerBooster extends Attachment{
  public PowerBooster(Weapon baseWeapon) throws AttachmentException {
    this.base = baseWeapon;
  }

  public int fire(int distance) throws WeaponException{
    return Double.valueOf(Math.floor(base.getBaseDamage()
            * (1 + ((double) base.getCurrentAmmo() / base.getMaxAmmo())))).intValue();
  }

  @Override
  public String toString() {
    return super.toString() + "PowerBooster";
  }
}
