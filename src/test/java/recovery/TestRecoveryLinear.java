package recovery;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestRecoveryLinear {

  @Test
  public void noRecoveryWhenNotHurt() {
    RecoveryLinear r1 = new RecoveryLinear(3);
    int maxLifePts = 30;
    int result = r1.calculateRecovery(maxLifePts, maxLifePts);
    assertEquals(maxLifePts, result);
  }

  @Test
  public void testRecoveryReallyHurts() {
    RecoveryLinear r = new RecoveryLinear(5);
    int maxLifePts = 30;
    int result = r.calculateRecovery(20, maxLifePts);
    assertEquals(25, result);
  }

  @Test
  public void testRecoveryBorder() {
    RecoveryLinear r = new RecoveryLinear(5);
    int result = r.calculateRecovery(25, 30);
    assertEquals(30, result);
  }

  @Test
  public void testRecoveryHurtLittle() {
    RecoveryLinear r = new RecoveryLinear(5);
    int result = r.calculateRecovery(28, 30);
    assertEquals(30, result);
  }

  @Test
  public void testRecoveryWhenDead() {
    RecoveryLinear r = new RecoveryLinear(5);
    int result = r.calculateRecovery(0, 30);
    assertEquals(0, result);
  }
}
