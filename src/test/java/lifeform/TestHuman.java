package lifeform;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestHuman {

  @Test
  public void testHumanInitialization() {
    Human h = new Human("Bob", 40, 0);
    assertEquals("Bob", h.getName());
    assertEquals(40, h.getCurrentLifePoints());
  }

  @Test
  public void testSetArmorPoints() {
    Human h = new Human("Bob", 40, 0);
    h.setArmorPoints(0);
    assertEquals(0, h.getArmorPoints());
  }

  @Test
  public void testGetArmorPoints() {
    Human h = new Human("Bob", 40, 0);
    assertEquals(0, h.getArmorPoints());
  }

  @Test
  public void testArmorLessZero() {
    Human h = new Human("Bob", 40, -1);
    assertEquals(0, h.getArmorPoints());
  }

  @Test
  public void testHumanAttackStrength() {
    Human h = new Human("Steve", 40, 0);
    assertEquals(5, h.getAttackStrength());
  }

  @Test
  public void testTakeHitNoArmor() {
    Human h = new Human("Steve", 40, 0);
    assertEquals(0, h.getArmorPoints());
    h.takeHit(10);
    assertEquals(30, h.getCurrentLifePoints());
  }

  @Test
  public void testDamageLessArmor() {
    Human h = new Human("Steve", 40, 10);
    h.takeHit(8);
    assertEquals(40, h.getCurrentLifePoints());
  }

  @Test
  public void testDamageGreaterArmor() {
    Human h = new Human("Steve", 40, 10);
    h.takeHit(15);
    assertEquals(35, h.getCurrentLifePoints());
  }

  @Test
  public void testDamageEqualArmor() {
    Human h = new Human("Steve", 40, 10);
    h.takeHit(10);
    assertEquals(40, h.getCurrentLifePoints());
  }
}
