package weapon;

public class Stabilizer extends Attachment{
  public Stabilizer(Weapon baseWeapon) {
    this.base = baseWeapon;
  }

  public int fire(int damage) {
    if(getCurrentAmmo() == 0){
      base.reload();
    }
    return Double.valueOf(Math.floor(base.getBaseDamage()
            + (base.getBaseDamage() * .25))).intValue();
  }

  @Override
  public String toString() {
    return super.toString() + " Stabilizer";
  }
}
