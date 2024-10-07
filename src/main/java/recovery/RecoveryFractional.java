package recovery;

public class RecoveryFractional implements RecoveryBehavior {
  private double percentRecovery;

  public RecoveryFractional(double recoveryFraction) {
    percentRecovery = recoveryFraction;
  }

  /**
   * @param currentLife
   * @param maxLife
   * @return the new amount of life points after recovery
   */
  public int calculateRecovery(int currentLife, int maxLife) {
    int recoveryPoints = (int) Math.ceil((currentLife * percentRecovery));
    int currLifePts = currentLife + recoveryPoints;
    if (currentLife == maxLife) {
      return maxLife;
    }
    if (currentLife + recoveryPoints > maxLife) {
      return maxLife;
    }
    return currLifePts;
  }

}
