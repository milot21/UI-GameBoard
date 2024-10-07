package lifeform;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests the functionality provided by the LifeForm class
 */
public class TestLifeForm {
  /**
   * When a LifeForm is created, it should know its name and how
   * many life points it has.
   */
  @Test
  public void testInitialization() {
    LifeForm entity;
    entity = new MockLifeForm("Bob", 40);
    assertEquals("Bob", entity.getName());
    assertEquals(40, entity.getCurrentLifePoints());
  }

  @Test
  public void testInitialization2() {
    LifeForm entity1 = new MockLifeForm("Fred", 40);
    LifeForm entity2 = new MockLifeForm("John", 20);
    assertEquals("Fred", entity1.getName());
    assertEquals(40, entity1.getCurrentLifePoints());
    assertEquals("John", entity2.getName());
    assertEquals(20, entity2.getCurrentLifePoints());
  }

  @Test
  public void testStoresLifePoints() {
    LifeForm entity = new MockLifeForm("Steve", 60);
    assertEquals(60, entity.getCurrentLifePoints());
  }

  @Test
  public void testGetName() {
    LifeForm entity = new MockLifeForm("Steve", 60);
    assertEquals("Steve", entity.getName());
  }

  @Test
  public void testTakeFirstHit() {
    LifeForm entity = new MockLifeForm("Steve", 60);
    entity.takeHit(15);
    assertEquals(45, entity.getCurrentLifePoints());
  }

  @Test
  public void testAfterFirstHit() {
    LifeForm entity = new MockLifeForm("Steve", 60);
    entity.takeHit(20);
    assertEquals(40, entity.getCurrentLifePoints());
    entity.takeHit(45);
    assertEquals(0, entity.getCurrentLifePoints());
  }

  @Test
  public void testAfterLastHit2() {
    LifeForm entity = new MockLifeForm("Steve", 60);
    entity.takeHit(40);
    assertEquals(20, entity.getCurrentLifePoints());
    entity.takeHit(20);
    assertEquals(0, entity.getCurrentLifePoints());
  }

  @Test
  public void testAttackStrength() {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    assertEquals(5, bob.getAttackStrength());
  }

  @Test
  public void testTakeHit() {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    bob.takeHit(15);
    assertEquals(25, bob.getCurrentLifePoints());
  }

  @Test
  public void testAttack() {
    LifeForm bob = new MockLifeForm("Bob", 40, 5);
    LifeForm steve = new MockLifeForm("Steve", 30, 8);
    bob.attack(steve);
    assertEquals(25, steve.getCurrentLifePoints());
  }

  @Test
  public void testDeadCantAttack() {
    LifeForm bob = new MockLifeForm("Bob", 0, 5);
    LifeForm steve = new MockLifeForm("Steve", 30, 8);
    bob.attack(steve);
    assertEquals(30, steve.getCurrentLifePoints());
  }
}

