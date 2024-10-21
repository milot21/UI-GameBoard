package weapon;

public class Stabilizer extends Attachment{
  public Stabilizer(Weapon baseWeapon) {
    this.base = baseWeapon;
  }

  public int fire(int distance) {

    if(getCurrentAmmo() == 0){
      base.reload();
    }
    if(distance <= getMaxRange()) {
      return Double.valueOf(Math.floor(base.getBaseDamage()
              + (base.getBaseDamage() * .25))).intValue();
    }
    return 0;
  }

  @Override
  public String toString() {
    return super.toString() + " Stabilizer";
  }
}
