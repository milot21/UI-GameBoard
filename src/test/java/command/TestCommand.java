package command;

import environment.Environment;
import exceptions.EnvironmentException;
import exceptions.WeaponException;
import gui.GameGUI;
import lifeform.LifeForm;
import lifeform.MockLifeForm;
import org.junit.Test;
import weapon.ChainGun;
import weapon.Weapon;

import static org.junit.Assert.assertEquals;

public class TestCommand {

  @Test
  public void testReload() throws WeaponException, EnvironmentException {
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
  public void testCommandDropWeapon() throws EnvironmentException {
    LifeForm l = new MockLifeForm("Bob",40,2);
    Weapon w = new ChainGun();
    DropWeaponCmd dW = new DropWeaponCmd(l);
    l.pickUpWeapon(w);
    assertEquals(true, l.hasWeapon());
    dW.execute();
    assertEquals(false, l.hasWeapon());
  }

  @Test
  public void testCommandWeapon1() throws EnvironmentException {
    LifeForm l = new MockLifeForm("Bob",40,2);
    Weapon w = new ChainGun();
    PickupWeapon1 pW1 =  new PickupWeapon1(l, w, Environment.getEnvironment(10,10));
    pW1.execute();
    assertEquals(true, l.hasWeapon());
  }
}
