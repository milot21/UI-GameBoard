package weapon;

import exceptions.WeaponException;

public class Scope extends Attachment{

  public Scope(Weapon base){
    this.base = base;
    Double.valueOf(Math.floor(base.getMaxRange() + 10)).intValue();
  }

  public int fire(int distance) throws WeaponException {
    if (distance < 0) {
      throw new WeaponException("Weapon distance can't be negative");
    }
    if(getMaxRange() < distance){
      Double.valueOf(Math.floor(getBaseDamage() + 5)).intValue();
    }
    else if(distance <= getMaxRange()){
      Double.valueOf(Math.floor(getBaseDamage()
              *(1+((double) (getMaxRange() - distance) / getMaxRange())))).intValue();
    }
    return 0;
  }

  @Override
  public int getMaxRange(){
    return base.getMaxRange();
  }

  @Override
  public String toString() {
    return base.toString() + "Scope";
  }
}
