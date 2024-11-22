package lifeform;

import exceptions.EnvironmentException;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestHuman {

  @Test
  public void testMaxSpeed() throws EnvironmentException {
    Human bob = new Human("Bob", 50, 0);
    assertEquals(3, bob.speed);
  }

  @Test
  public void testHumanInitialization() throws EnvironmentException {
    Human h = new Human("Bob", 40, 0);
    assertEquals("Bob", h.getName());
    assertEquals(40, h.getCurrentLifePoints());
  }

  @Test
  public void testSetArmorPoints() throws EnvironmentException {
    Human h = new Human("Bob", 40, 0);
    h.setArmorPoints(0);
    assertEquals(0, h.getArmorPoints());
  }

  @Test
  public void testGetArmorPoints() throws EnvironmentException {
    Human h = new Human("Bob", 40, 0);
    assertEquals(0, h.getArmorPoints());
  }

  @Test
  public void testArmorLessZero() throws EnvironmentException {
    Human h = new Human("Bob", 40, -1);
    assertEquals(0, h.getArmorPoints());
  }

  @Test
  public void testHumanAttackStrength() throws EnvironmentException {
    Human h = new Human("Steve", 40, 0);
    assertEquals(5, h.getAttackStrength());
  }

  @Test
  public void testTakeHitNoArmor() throws EnvironmentException {
    Human h = new Human("Steve", 40, 0);
    assertEquals(0, h.getArmorPoints());
    h.takeHit(10);
    assertEquals(30, h.getCurrentLifePoints());
  }

  @Test
  public void testDamageLessArmor() throws EnvironmentException {
    Human h = new Human("Steve", 40, 10);
    h.takeHit(8);
    assertEquals(40, h.getCurrentLifePoints());
  }

  @Test
  public void testDamageGreaterArmor() throws EnvironmentException {
    Human h = new Human("Steve", 40, 10);
    h.takeHit(15);
    assertEquals(35, h.getCurrentLifePoints());
  }

  @Test
  public void testDamageEqualArmor() throws EnvironmentException {
    Human h = new Human("Steve", 40, 10);
    h.takeHit(10);
    assertEquals(40, h.getCurrentLifePoints());
  }
}
