package lifeform;

/**
 * Keeps track of the information associated with a simple life form.
 * Also provides the functionality related to the life form.
 */
public abstract class LifeForm {
  private String myName;
  protected int currentLifePoints;
  protected int attackStrength;

  /**
   * Create an instance
   *
   * @param name   the name of the life form
   * @param points the current starting life points of the life form
   */
  public LifeForm(String name, int points) {
    myName = name;
    currentLifePoints = points;
  }

  /**
   * @param name
   * @param points
   * @param attack
   */
  public LifeForm(String name, int points, int attack) {
    myName = name;
    currentLifePoints = points;
    attackStrength = attack;
  }

  /**
   * @return the name of the life form.
   */
  public String getName() {
    return myName;
  }

  /**
   * @return the amount of current life points the life form has.
   */
  public int getCurrentLifePoints() {

    return currentLifePoints;
  }

  /**
   * update the amount of life points
   *
   * @param damage
   */
  public void takeHit(int damage) {
    if (damage >= currentLifePoints) {
      currentLifePoints = 0;
    } else {
      currentLifePoints = currentLifePoints - damage;
    }
  }

  public void setCurrentLifePoints(int currentLifePoints) {
    this.currentLifePoints = currentLifePoints;
  }

  public int getAttackStrength() {
    return attackStrength;
  }

  /**
   * Allows a LifeForm to attack a different LifeForm
   * @param opponent
   */
  public void attack(LifeForm opponent) {
    if (this.getCurrentLifePoints() > 0) {
      opponent.takeHit(this.getAttackStrength());
    }
  }
}
