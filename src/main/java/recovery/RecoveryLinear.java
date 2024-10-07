package recovery;

public class RecoveryLinear implements RecoveryBehavior {
  private int recoveryStep;

  public RecoveryLinear(int recoveryAmount) {
    recoveryStep = recoveryAmount;
  }

  @Override
  public int calculateRecovery(int currentLife, int maxLife) {
    if (currentLife == 0) {
      return 0;
    }
    if (currentLife == maxLife) {
      return maxLife;
    }
    if (currentLife + recoveryStep > maxLife) {
      return maxLife;
    } else {
      return currentLife + recoveryStep;
    }
  }
}
