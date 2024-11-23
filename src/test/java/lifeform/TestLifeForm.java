package lifeform;

import static org.junit.Assert.assertEquals;

import environment.Environment;
import exceptions.EnvironmentException;
import exceptions.WeaponException;
import gameplay.SimpleTimer;
import gameplay.TimerObserver;
import org.junit.Test;
import weapon.ChainGun;
import weapon.Pistol;
import weapon.PlasmaCannon;
import weapon.Weapon;

/**
 * Tests the functionality provided by the LifeForm class
 */
public class TestLifeForm {

  @Test
  public void testDefaultNorth() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 50, 5);
    assertEquals(1, bob.getDirection());
  }

  @Test
  public void testChangeDirection() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 50, 5);
    assertEquals(1, bob.getDirection());
    bob.moveDown();
    assertEquals(3, bob.getDirection());
    bob.moveLeft();
    assertEquals(2, bob.getDirection());
    bob.moveRight();
    assertEquals(4, bob.getDirection());
  }

  @Test
  public void testStoreValidRowCol() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    bob.setLocation(1, 2);
    assertEquals(1, bob.getCol());
    assertEquals(2, bob.getRow());
  }

  @Test
  public void testRowColInitialized() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    assertEquals(-1, bob.getRow());
    assertEquals(-1, bob.getCol());
  }

  @Test
  public void testSetLocationNegative() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    bob.setLocation(-1, 2);
    assertEquals(-1, bob.getRow());
    assertEquals(-1, bob.getCol());

  }


  ////////////////////////////////////////////////
  //Singleton Tests above
  ////////////////////////////////////////////////

  /**
   * When a LifeForm is created, it should know its name and how
   * many life points it has.
   */
  @Test
  public void testInitialization() throws EnvironmentException {
    LifeForm entity;
    entity = new MockLifeForm("Bob", 40);
    assertEquals("Bob", entity.getName());
    assertEquals(40, entity.getCurrentLifePoints());
  }

  @Test
  public void testInitialization2() throws EnvironmentException {
    LifeForm entity1 = new MockLifeForm("Fred", 40);
    LifeForm entity2 = new MockLifeForm("John", 20);
    assertEquals("Fred", entity1.getName());
    assertEquals(40, entity1.getCurrentLifePoints());
    assertEquals("John", entity2.getName());
    assertEquals(20, entity2.getCurrentLifePoints());
  }

  @Test
  public void testStoresLifePoints() throws EnvironmentException {
    LifeForm entity = new MockLifeForm("Steve", 60);
    assertEquals(60, entity.getCurrentLifePoints());
  }

  @Test
  public void testGetName() throws EnvironmentException {
    LifeForm entity = new MockLifeForm("Steve", 60);
    assertEquals("Steve", entity.getName());
  }

  @Test
  public void testTakeFirstHit() throws EnvironmentException {
    LifeForm entity = new MockLifeForm("Steve", 60);
    entity.takeHit(15);
    assertEquals(45, entity.getCurrentLifePoints());
  }

  @Test
  public void testAfterFirstHit() throws EnvironmentException {
    LifeForm entity = new MockLifeForm("Steve", 60);
    entity.takeHit(20);
    assertEquals(40, entity.getCurrentLifePoints());
    entity.takeHit(45);
    assertEquals(0, entity.getCurrentLifePoints());
  }

  @Test
  public void testAfterLastHit2() throws EnvironmentException {
    LifeForm entity = new MockLifeForm("Steve", 60);
    entity.takeHit(40);
    assertEquals(20, entity.getCurrentLifePoints());
    entity.takeHit(20);
    assertEquals(0, entity.getCurrentLifePoints());
  }

  @Test
  public void testAttackStrength() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    assertEquals(5, bob.getAttackStrength());
  }

  @Test
  public void testTakeHit() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    bob.takeHit(15);
    assertEquals(25, bob.getCurrentLifePoints());
  }

  @Test
  public void testAttack() throws WeaponException, EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    LifeForm steve = new MockLifeForm("Steve", 30, 8);
    bob.attack(steve,5);
    assertEquals(25, steve.getCurrentLifePoints());
  }

  @Test
  public void testDeadCantAttack1() throws WeaponException, EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 0, 5);
    LifeForm steve = new MockLifeForm("Steve", 30, 8);
    bob.attack(steve,10);
    assertEquals(30, steve.getCurrentLifePoints());
  }

  @Test
  public void testPickUpWeapon() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    PlasmaCannon p = new PlasmaCannon();
    assertEquals(true, bob.pickUpWeapon(p));
  }

  @Test
  public void testCantPickUp2Weapons() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    PlasmaCannon p = new PlasmaCannon();
    assertEquals(true, bob.pickUpWeapon(p));
    ChainGun c = new ChainGun();
    assertEquals(false, bob.pickUpWeapon(c));
  }

  @Test
  public void testDropWeapon() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    PlasmaCannon p = new PlasmaCannon();
    assertEquals(true, bob.pickUpWeapon(p));
    assertEquals(p, bob.dropWeapon(Environment.getEnvironment(10,10)));
  }

  @Test
  public void testWeaponAmmoInRange() throws WeaponException, EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    LifeForm steve = new MockLifeForm("Steve", 60, 2);
    PlasmaCannon p = new PlasmaCannon();
    bob.pickUpWeapon(p);
    bob.attack(steve, 10);
    assertEquals(10, steve.getCurrentLifePoints());
    assertEquals(3, p.getCurrentAmmo());
  }

  @Test
  public void testWeaponAmmoInRange2() throws WeaponException, EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    LifeForm steve = new MockLifeForm("Steve", 60, 2);
    ChainGun c = new ChainGun();
    bob.pickUpWeapon(c);
    bob.attack(steve, 20);
    assertEquals(55, steve.getCurrentLifePoints());
  }

  @Test
  public void testWeaponAmmoInRange3() throws WeaponException, EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    LifeForm steve = new MockLifeForm("Steve", 60, 2);
    Pistol r = new Pistol();
    bob.pickUpWeapon(r);
    bob.attack(steve, 5);
    assertEquals(49, steve.getCurrentLifePoints());
  }

  @Test
  public void testMeleeOutOfRange() throws WeaponException, EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    LifeForm steve = new MockLifeForm("Steve", 60, 2);
    bob.attack(steve, 8);
    assertEquals(60, steve.getCurrentLifePoints());
  }

  @Test
  public void testDeadCantAttack() throws WeaponException, EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 0, 5);
    LifeForm steve = new MockLifeForm("Steve", 60, 2);
    bob.attack(steve, 8);
    assertEquals(60, steve.getCurrentLifePoints());
  }

  @Test
  public void testReload() throws WeaponException, EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    PlasmaCannon p = new PlasmaCannon();
    bob.pickUpWeapon(p);
    p.fire(10);
    assertEquals(3, p.getCurrentAmmo());
    p.reload();
    assertEquals(4, p.getCurrentAmmo());
  }


}

