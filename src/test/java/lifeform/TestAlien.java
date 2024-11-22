package lifeform;

import exceptions.EnvironmentException;
import exceptions.RecoveryRateException;
import gameplay.SimpleTimer;
import org.junit.Test;
import recovery.RecoveryLinear;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class TestAlien {

  @Test
  public void testMaxSpeed() throws EnvironmentException, RecoveryRateException {
    Alien a = new Alien("alien", 40,
            new RecoveryLinear(5), 2);
    assertEquals(2, a.speed);
  }

  @Test
  public void testAlienInitialization() throws RecoveryRateException, EnvironmentException {
    Alien a = new Alien("alien", 40);
    assertEquals("alien", a.getName());
    assertEquals(40, a.getCurrentLifePoints());
  }

  @Test
  public void testGetMaxLifePoints() throws RecoveryRateException, EnvironmentException {
    Alien a = new Alien("alien", 60);
    assertEquals(60, a.getMaxLifePoints());
  }

  @Test
  public void testAlienLinearRecovery() throws RecoveryRateException, EnvironmentException {
    Alien a = new Alien("alien", 40, new RecoveryLinear(5));
    a.takeHit(10);
    a.recover();
    assertEquals(35, a.getCurrentLifePoints());
  }

  @Test
  public void testAlienAttackStrength() throws RecoveryRateException, EnvironmentException {
    Alien a = new Alien("alien", 40);
    assertEquals(10, a.getAttackStrength());
    Alien b = new Alien("alienb", 40,
            new RecoveryLinear(5));
    assertEquals(10, b.getAttackStrength());
    Alien c = new Alien("alienc", 40,
            new RecoveryLinear(5), 8);
    assertEquals(10, c.getAttackStrength());
  }

  @Test
  public void testRecoveryRateInitialization() throws RecoveryRateException, EnvironmentException {
    Alien a = new Alien("alien", 40,
            new RecoveryLinear(5), 2);
    assertEquals(2, a.getRecoveryRate());
  }

  @Test
  public void testRecoveryRateZero() throws RecoveryRateException, EnvironmentException {
    Alien a = new Alien("alien", 40,
            new RecoveryLinear(5), 0);
    assertEquals(0, a.getRecoveryRate());
  }

  @Test
  public void testRecoveryRate3() throws RecoveryRateException, EnvironmentException {
    Alien a = new Alien("alien", 40,
            new RecoveryLinear(5), 3);
    a.takeHit(20);
    SimpleTimer s = new SimpleTimer();
    s.addTimeObserver(a);
    s.timeChanged();
    assertEquals(20, a.getCurrentLifePoints());
    s.timeChanged();
    s.timeChanged();
    assertEquals(25, a.getCurrentLifePoints());
    s.timeChanged();
    s.timeChanged();
    s.timeChanged();
    assertEquals(30, a.getCurrentLifePoints());
    s.timeChanged();
    s.timeChanged();
    s.timeChanged();
    assertEquals(35, a.getCurrentLifePoints());
  }

  @Test
  public void testRecoveryRate2() throws RecoveryRateException, EnvironmentException {
    Alien a = new Alien("alien", 40,
            new RecoveryLinear(5), 2);
    a.takeHit(10);
    SimpleTimer s = new SimpleTimer();
    s.addTimeObserver(a);
    s.timeChanged();
    assertEquals(30, a.getCurrentLifePoints());
    s.timeChanged();
    assertEquals(35, a.getCurrentLifePoints());
    s.timeChanged();
    assertEquals(35, a.getCurrentLifePoints());
    s.timeChanged();
    assertEquals(40, a.getCurrentLifePoints());
  }

  @Test
  public void testCombatRecoveryRate() throws RecoveryRateException, EnvironmentException {
    Alien a = new Alien("alien", 40,
            new RecoveryLinear(5), 2);
    a.takeHit(10);
    SimpleTimer s = new SimpleTimer();
    s.addTimeObserver(a);
    s.timeChanged();
    assertEquals(30, a.getCurrentLifePoints());
    s.timeChanged();
    assertEquals(35, a.getCurrentLifePoints());
  }

  @Test
  public void testTimeChanged() throws RecoveryRateException {
    SimpleTimer s = new SimpleTimer();
    s.timeChanged();
    s.timeChanged();
    s.timeChanged();
    assertEquals(3, s.getRound());
  }

  @Test
  public void testRemoveTimeObserver() throws RecoveryRateException, EnvironmentException {
    Alien a = new Alien("alien", 40,
            new RecoveryLinear(5), 1);
    a.takeHit(10);
    SimpleTimer s = new SimpleTimer();
    s.addTimeObserver(a);
    s.timeChanged();
    assertEquals(35, a.getCurrentLifePoints());
    s.removeTimeObserver(a);
    s.timeChanged();
    assertEquals(35, a.getCurrentLifePoints());
  }

  @Test(expected = RecoveryRateException.class)
  public void testRecoveryRateException() throws RecoveryRateException, EnvironmentException {
    Alien a = new Alien("alien", 40,
            new RecoveryLinear(5), -2);
    throw new RecoveryRateException("Negative RecoveryRate");
  }
}
