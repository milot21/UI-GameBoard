package recovery;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestRecoveryNone {
  @Test
  public void testRecoveryNoneCEqualM() {
    RecoveryNone n = new RecoveryNone();
    assertEquals(60, n.calculateRecovery(60, 60));

  }

  @Test
  public void testRecoveryNoneCLessM() {
    RecoveryNone n = new RecoveryNone();
    assertEquals(40, n.calculateRecovery(40, 60));
  }
}
