package environment;

import exceptions.EnvironmentException;
import exceptions.RecoveryRateException;
import exceptions.WeaponException;
import lifeform.Alien;
import lifeform.Human;
import lifeform.LifeForm;
import lifeform.MockLifeForm;
import org.junit.Test;
import weapon.ChainGun;
import weapon.PlasmaCannon;
import weapon.Weapon;

import static org.junit.Assert.*;

public class TestEnvironment {

  @Test
  public void testInitializeSingletonEnvironment() throws EnvironmentException, RecoveryRateException {
    Environment e = Environment.getEnvironment(10,10);
    Environment e2 = Environment.getEnvironment(5,5);
//    Human Milot = new Human("Milot", 100, 40);
//    //assertEquals(100, e.getNumCols());
//    e.addLifeForm(Milot, 9, 9);
//
//    assertEquals(e.getLifeForm(9,9), Milot);
//    Alien alien = new Alien("Buzz", 100);
//    e.addLifeForm(alien, 1,1);
//    assertEquals(e.getLifeForm(1,1), alien);
//    e.clearBoard();
//    assertEquals(e.getLifeForm(1,1), null );
    assertEquals(e.getNumCols(), 10);
    assertEquals(e.getNumRows(), 10);
  }
  @Test
  public void testAddWeapon() throws EnvironmentException{
    Environment e = Environment.getEnvironment(5, 5);
    Weapon PC = new PlasmaCannon();
    Weapon CG = new ChainGun();

//    boolean addPC = e.addWeapon(PC,2,2);
//    assertTrue("weapon at location (2,2)", addPC);
//    boolean addCG = e.addWeapon(CG, 2,2);
//    assertTrue("weapon CG at location 2,2", addCG);
  }

  @Test
  public void testRemoveWeapon() throws EnvironmentException{
    Environment e = Environment.getEnvironment(5, 5);
    Weapon PC = new PlasmaCannon();
    Weapon CG = new ChainGun();

//    boolean addPC = e.addWeapon(PC,2,2);
//    assertTrue("weapon at location (2,2)", addPC);
//    boolean addCG = e.addWeapon(CG, 2,2);
//    assertTrue("weapon CG at location 2,2", addCG);
//
//    Weapon rmCG = e.removeWeapon(CG, 2,2 );
//    assertEquals(CG, rmCG);
//    Weapon rmPC = e.removeWeapon(PC, 2, 2);
//    assertEquals(PC, rmPC);
  }
  @Test
  public void testGetLifeformDistanceSameRow() throws EnvironmentException {
    Environment e = Environment.getEnvironment(3, 3);
    e.clearBoard();
    MockLifeForm l1 = new MockLifeForm("Bob", 5);
    MockLifeForm l2 = new MockLifeForm("Frank", 5);
    e.addLifeForm(l1, 0, 0);
    e.addLifeForm(l2, 0, 2);
    l1.setLocation(0, 0);
    l2.setLocation(2, 0);
    assertEquals(10.0, e.getDistance(l1, l2), 0.1);
  }
  @Test
  public void testGetLifeformDistanceSameCol() throws EnvironmentException {
    Environment e = Environment.getEnvironment(3, 3);
    e.clearBoard();
    MockLifeForm l2 = new MockLifeForm("Frank", 5);
    MockLifeForm l3 = new MockLifeForm("John", 5);
    e.addLifeForm(l2, 0, 2);
    e.addLifeForm(l3, 2, 2);
    l2.setLocation(2, 0);
    l3.setLocation(2, 2);
    assertEquals(10.0, e.getDistance(l2, l3), 0.1);
  }

  @Test
  public void testGetLifeformDistanceDiffRowCol() throws EnvironmentException {
    Environment e = Environment.getEnvironment(3, 3);
    e.clearBoard();
    MockLifeForm l1 = new MockLifeForm("Bob", 5);
    MockLifeForm l3 = new MockLifeForm("John", 5);
    e.addLifeForm(l1, 0, 0);
    e.addLifeForm(l3, 2, 2);
    l1.setLocation(0, 0);
    l3.setLocation(2, 2);
    assertEquals(14.1, e.getDistance(l1, l3), 0.1);
  }

  @Test
  public void testGetPointDistance() throws EnvironmentException {
    Environment e = Environment.getEnvironment(3, 3);
    e.clearBoard();
    assertEquals(10.0, e.getDistance(0, 0, 0, 2), 0.1);
    assertEquals(14.1, e.getDistance(0, 0, 2, 2), 0.1);
  }

  @Test(expected = EnvironmentException.class)
  public void testGetPointDistance2() throws EnvironmentException {
    Environment e = Environment.getEnvironment(3, 3);
    e.clearBoard();
    assertEquals(10.0, e.getDistance(-1, 0, 0, 2), 0.1);
    assertEquals(14.1, e.getDistance(0, 0, -2, 2), 0.1);
  }

  /////////////////////////////////////////////////////////
  //Singleton Tests Above
  /////////////////////////////////////////////////////////
//  @Test
//  public void testEnvironmentInitialization() throws EnvironmentException {
//    Environment e = Environment.getEnvironment(1, 1);
//    e.getLifeForm(1, 0);
//    assertNull(e.getLifeForm(1, 0));
//  }

//  @Test
//  public void testAddLifeForm() throws EnvironmentException{
//    Environment e = Environment.getEnvironment(2, 3);
//    LifeForm bob = new MockLifeForm("bob", 20);
//    e.addLifeForm(bob, 1, 2);
//    assertEquals(bob, e.getLifeForm(1, 2));
//  }

//  @Test
//  public void testAddToFull() throws EnvironmentException{
//    Environment e =  Environment.getEnvironment(1, 2);
//    LifeForm bob = new MockLifeForm("bob", 20);
//    LifeForm fred = new MockLifeForm("fred", 20);
//    LifeForm john = new MockLifeForm("john", 20);
//    e.addLifeForm(bob, 0, 0);
//    e.addLifeForm(fred, 0, 1);
//    e.addLifeForm(john, 0, 1);
//    assertFalse(e.addLifeForm(john, 0, 1));
//  }

//  @Test
//  public void testAddToExistingCell() throws EnvironmentException {
//    Environment e =  Environment.getEnvironment(2, 2);
//    LifeForm alice = new MockLifeForm("alice", 40);
//    LifeForm fred = new MockLifeForm("fred", 60);
//    e.addLifeForm(alice, 0, 0);
//    e.addLifeForm(fred, 0, 0);
//  }

//  @Test
//  public void testRemoveLifeForm() throws EnvironmentException {
//    Environment e =  Environment.getEnvironment(2, 3);
//    LifeForm bob = new MockLifeForm("bob", 20);
//    e.addLifeForm(bob, 1, 2);
//    assertEquals(bob, e.getLifeForm(1, 2));
//    e.removeLifeForm(1, 2);
//    assertNull(e.getLifeForm(1, 2));
//  }

//  @Test
//  public void testRemoveLifeForm2() throws EnvironmentException{
//    Environment e = Environment.getEnvironment(2, 3);
//    LifeForm bob = new MockLifeForm("bob", 20);
//    LifeForm fred = new MockLifeForm("fred", 20);
//    e.addLifeForm(bob, 1, 1);
//    assertEquals(bob, e.getLifeForm(1, 1));
//    e.addLifeForm(fred, 1, 2);
//    assertEquals(fred, e.getLifeForm(1, 2));
//    e.removeLifeForm(1, 1);
//    assertNull(e.getLifeForm(1, 1));
//  }
}
