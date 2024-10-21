package weapon;

import exceptions.WeaponException;

public class Scope extends Attachment{

  public Scope(Weapon base){
    this.base = base;
    //Double.valueOf(Math.floor(base.getMaxRange() + 10)).intValue();
  }

  public int fire(int distance) throws WeaponException {
    if (distance < 0) {
      throw new WeaponException("Weapon distance can't be negative");
    }
    int baseDamage = base.fire(distance);
    double newDamage = baseDamage + 5;
    if(getMaxRange() < distance && distance <= getMaxRange()+10){
      Double.valueOf(Math.floor(newDamage)).intValue();
    }
    else if (distance <= getMaxRange()) {
      double newDamageTwo = baseDamage * (1 + ((getMaxRange() - (distance) / getMaxRange())));
      Double.valueOf(Math.floor(newDamageTwo)).intValue();
    }
    return 0;
  }

  @Override
  public int getMaxRange(){
    return base.getMaxRange();
  }

  @Override
  public String toString() {
    return base.toString() + " +Scope";
  }

  @Override
  public int getNumAttachments() {
    if (this.toString().contains(" +Scope")) {
      return 1 + base.getNumAttachments();
    }
    return base.getNumAttachments();
  }
}
