package command;

import environment.Environment;
import exceptions.EnvironmentException;
import exceptions.WeaponException;
import gui.GameGUI;
import lifeform.LifeForm;
import lifeform.MockLifeForm;
import org.junit.Test;
import weapon.ChainGun;
import weapon.Pistol;
import weapon.Weapon;

import static org.junit.Assert.assertEquals;

public class TestCommand {

  @Test
  public void testMove() throws EnvironmentException {
    Environment e = Environment.getEnvironment(10,10);
    LifeForm bob = new MockLifeForm("Bob",40,2);
    e.addLifeForm(bob,1,1);
    MoveCmd move = new MoveCmd(bob);
    bob.moveDown();
    move.execute();
    assertEquals(1, bob.getRow());
  }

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
  public void testTurnNorth() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob",40,2);
    TurnNorthCmd tN = new TurnNorthCmd(bob);
    tN.execute();
    assertEquals(1, bob.getDirection());
  }

  @Test
  public void testTurnSouth() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob",40,2);
    TurnSouthCmd tS = new TurnSouthCmd(bob);
    tS.execute();
    assertEquals(3, bob.getDirection());

  }
  @Test
  public void testTurnEast() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob",40,2);
    TurnEastCmd tE = new TurnEastCmd(bob);
    tE.execute();
    assertEquals(4, bob.getDirection());
  }

  @Test
  public void testTurnWest() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob",40,2);
    TurnWestCmd tW = new TurnWestCmd(bob);
    tW.execute();
    assertEquals(2, bob.getDirection());
  }

  @Test
  public void testCommandDropWeapon() throws EnvironmentException {
    LifeForm l = new MockLifeForm("Bob",40,2);
    Weapon w = new ChainGun();
    DropWeaponCmd dW = new DropWeaponCmd(l, Environment.getEnvironment(10,10));
    l.pickUpWeapon(w);
    assertEquals(true, l.hasWeapon());
    dW.execute();
    assertEquals(false, l.hasWeapon());
  }

//  @Test
//  public void testDropNoSpace() throws EnvironmentException {
//    Environment e = Environment.getEnvironment(10,10);
//    LifeForm l = new MockLifeForm("Bob",40,2);
//    Weapon w = new ChainGun();
//    Weapon w2 = new Pistol();
//    Weapon w3 = new ChainGun();
//    e.addLifeForm(l,1,1);
//    e.addWeapon(w,1,1);
//    l.pickUpWeapon(w);
//    e.addWeapon(w2,1,1);
//    e.addWeapon(w3,1,1);
//    DropWeaponCmd dW = new DropWeaponCmd(l);
//    dW.execute();
//    assertEquals(true, l.hasWeapon());
//  }


  @Test
  public void testCommandWeapon1() throws EnvironmentException {
    Environment e = Environment.getEnvironment(10,10);
    LifeForm l = new MockLifeForm("Bob",40,2);
    Weapon w = new ChainGun();
    e.addLifeForm(l,1,1);
    e.addWeapon(w,1,1);
    PickupWeapon1 pW1 =  new PickupWeapon1(l, w, Environment.getEnvironment(10,10));
    pW1.execute();
    assertEquals(true, l.hasWeapon());
  }

  @Test
  public void testCommandWeapon2() throws EnvironmentException, WeaponException {
    Environment e = Environment.getEnvironment(10,10);
    LifeForm l = new MockLifeForm("Bob",40,2);
    Weapon w = new ChainGun();
    e.addLifeForm(l,1,1);
    e.addWeapon(w,1,1);
    PickupWeapon1 pW1 =  new PickupWeapon1(l, w, Environment.getEnvironment(10,10));
    pW1.execute();
    assertEquals(true, l.hasWeapon());
    Weapon w2 = new Pistol();
    e.addWeapon(w2,1,1);
    PickupWeapon2 pW2 = new PickupWeapon2(l, w2, Environment.getEnvironment(10,10));
    pW2.execute();
    assertEquals(w, l.getWeapon());
  }

}
