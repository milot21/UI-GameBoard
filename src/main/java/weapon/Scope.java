package weapon;

import exceptions.WeaponException;

public class Scope extends Attachment{
private int newRange;
  public Scope(Weapon base){
    this.base = base;
    newRange = base.getMaxRange() + 10;
    //Double.valueOf(Math.floor(base.getMaxRange() + 10)).intValue();
  }
  @Override
  public int fire(int distance) throws WeaponException {
    if (distance < 0) {
      throw new WeaponException("Weapon distance can't be negative");
    }
    if (distance > newRange) {
      base.fire(distance);
      return 0;
    }
    if (distance > base.getMaxRange()) {
      return base.fire(base.getMaxRange()) + 5;

    } else {
      double scopeDamage = base.fire(distance) * (1 + (((double) (newRange - distance) / newRange)));
      return Double.valueOf(Math.floor(scopeDamage)).intValue();
    }
  }

  @Override
  public int getMaxRange(){
    return newRange;
  }

  @Override
  public String toString() {
    return base.toString() + " +Scope";
  }

  @Override
  public int getNumAttachments() {
    return 1 + base.getNumAttachments();
  }
}
