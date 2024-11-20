package lifeform;

import exceptions.EnvironmentException;
import exceptions.RecoveryRateException;
import gameplay.SimpleTimer;
import gameplay.TimerObserver;
import recovery.RecoveryBehavior;

/**
 * Alien class that extends lifeform and has 3 instance variables.
 */
public class Alien extends LifeForm implements TimerObserver {
  private int maxLifePoints;
  private int recoveryRate;
  private RecoveryBehavior recoveryBehavior;


  /**
   * @param name
   * @param maxLifePoints
   * @throws RecoveryRateException
   */
  public Alien(String name, int maxLifePoints) throws RecoveryRateException, EnvironmentException {
    super(name, maxLifePoints);
    this.maxLifePoints = maxLifePoints;
    attackStrength = 10;

    speed = 2;
  }

  /**
   * Main constructor of Alien
   *
   * @param name
   * @param maxLifePoints
   * @param behavior
   * @throws RecoveryRateException
   */
  public Alien(String name, int maxLifePoints, RecoveryBehavior behavior)
      throws RecoveryRateException, EnvironmentException {
    super(name, maxLifePoints);
    this.maxLifePoints = maxLifePoints;
    recoveryBehavior = behavior;
    attackStrength = 10;

    speed = 2;
  }

  /**
   * @param name
   * @param maxLifePoints
   * @param behavior
   * @param recoveryRate
   * @throws RecoveryRateException
   */
  public Alien(String name, int maxLifePoints, RecoveryBehavior behavior,
               int recoveryRate) throws RecoveryRateException, EnvironmentException {
    super(name, maxLifePoints);
    this.maxLifePoints = maxLifePoints;
    recoveryBehavior = behavior;
    this.recoveryRate = recoveryRate;
    attackStrength = 10;
    if (recoveryRate < 0) {
      throw new RecoveryRateException("Negative Recovery Not Allowed");
    }

    speed = 2;
  }

  public int getMaxLifePoints() {
    return maxLifePoints;
  }

  public int getRecoveryRate() {
    return recoveryRate;
  }

  protected void recover() {
    int life = getCurrentLifePoints();
    int max = getMaxLifePoints();
    int r = recoveryBehavior.calculateRecovery(getCurrentLifePoints(),
            getMaxLifePoints());
    setCurrentLifePoints(r);
  }

  @Override
  public void updateTime(int time) {
    if ((recoveryRate != 0) && (time % recoveryRate == 0)) {
      this.recover();
    }
  }
  @Override
  public String toString() {
    return "Alien";
  }
}
