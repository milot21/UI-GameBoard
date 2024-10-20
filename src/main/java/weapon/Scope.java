package weapon;

import exceptions.WeaponException;

public class Scope extends Attachment{

  public Scope(Weapon base){
    this.base = base;
    Double.valueOf(Math.floor(base.getMaxRange() + 10)).intValue();
  }

  public int fire(int distance) throws WeaponException {
    if(base.getMaxRange() < distance){
      Double.valueOf(Math.floor(base.getBaseDamage() + 5)).intValue();
    }
    else{
      Double.valueOf(Math.floor(base.getBaseDamage()
              *(1+((double) (getMaxRange() - distance) / distance)))).intValue();
    }
    return base.getBaseDamage();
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
