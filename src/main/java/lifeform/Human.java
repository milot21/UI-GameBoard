package lifeform;

import exceptions.EnvironmentException;

public class Human extends LifeForm {
  private int armorPoints;

  /**
   * Constructor of Human.
   *
   * @param name
   * @param lifepoints
   * @param armor
   */
  public Human(String name, int lifepoints, int armor) throws EnvironmentException {
    super(name, lifepoints, armor);
    attackStrength = 5;
    if (armor < 0) {
      armorPoints = 0;
    } else {
      armorPoints = armor;
    }
    speed = 3;
  }

  @Override
  public void takeHit(int damage) {
    if (armorPoints == 0) {
      currentLifePoints = currentLifePoints - damage;
    }
    if (armorPoints < damage && armorPoints != 0) {
      int damageLeft = damage - armorPoints;
      currentLifePoints = currentLifePoints - damageLeft;
    }
  }

  /**
   * @return the number of armor points
   */
  public int getArmorPoints() {
    return armorPoints;
  }

  /**
   * set the number of armor points
   *
   * @param points
   */
  public void setArmorPoints(int points) {
    if (points < 0) {
      armorPoints = 0;
    } else {
      armorPoints = points;
    }
  }
  @Override
  public String toString() {
    return "Human";
  }
}
