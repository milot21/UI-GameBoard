package command;

import exceptions.WeaponException;
import lifeform.LifeForm;
import lifeform.MockLifeForm;
import org.junit.Test;
import weapon.ChainGun;
import weapon.Weapon;

import static org.junit.Assert.assertEquals;

public class TestCommand {

  @Test
  public void testReload() throws WeaponException {
    LifeForm l = new MockLifeForm("Bob",40,2);
    Weapon w = new ChainGun();
    LifeForm l2 = new MockLifeForm("Jim",50,4);
    ReloadCmd rC = new ReloadCmd(w);
    l.pickUpWeapon(w);
    l.attack(l2, 20);
    assertEquals(39, w.getCurrentAmmo());
    rC.execute();
    assertEquals(40, w.getCurrentAmmo());

  }
  @Test
  public void testCommandDropWeapon() {
    LifeForm l = new MockLifeForm("Bob",40,2);
    Weapon w = new ChainGun();
    DropWeaponCmd dW = new DropWeaponCmd(l);
    l.pickUpWeapon(w);
    assertEquals(true, l.hasWeapon());
    dW.execute();
    assertEquals(false, l.hasWeapon());
  }

  @Test
  public void testCommandWeapon1() {
    LifeForm l = new MockLifeForm("Bob",40,2);
    Weapon w = new ChainGun();
    PickupWeapon1 pW1 =  new PickupWeapon1(l, w);
    pW1.execute();
    assertEquals(true, l.hasWeapon());
  }
}
