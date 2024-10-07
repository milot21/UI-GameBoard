package recovery;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestRecoveryFractional {

  @Test
  public void testFRecoveryNotHurt() {
    RecoveryFractional r = new RecoveryFractional((1.0 / 10));
    int result = r.calculateRecovery(60, 60);
    assertEquals(60, result);
  }

  @Test
  public void testFRecoveryReallyHurts() {
    RecoveryFractional r = new RecoveryFractional((1.0 / 10));
    int result = r.calculateRecovery(50, 60);
    assertEquals(55, result);
  }

  @Test
  public void testFRecoveryReallyHurts2() {
    RecoveryFractional r = new RecoveryFractional((1.0 / 4));
    int result = r.calculateRecovery(50, 60);
    assertEquals(60, result);
  }

  @Test
  public void testFRecoveryHurt() {
    RecoveryFractional r = new RecoveryFractional((1.0 / 10));
    int result = r.calculateRecovery(40, 60);
    assertEquals(44, result);
  }

  @Test
  public void testFRecoveryPartial() {
    RecoveryFractional r = new RecoveryFractional((1.0 / 10));
    int result = r.calculateRecovery(30, 40);
    assertEquals(33, result);
  }

  @Test
  public void testFRecoveryDead() {
    RecoveryFractional r = new RecoveryFractional((1.0 / 10));
    int result = r.calculateRecovery(0, 60);
    assertEquals(0, result);
  }
}
