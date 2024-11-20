package lifeform;

import environment.Environment;
import exceptions.EnvironmentException;
import exceptions.WeaponException;
import weapon.Weapon;


/**
 * Keeps track of the dinformation associated with a simple life form.
 * Also provides the functionality related to the life form.
 */
public abstract class LifeForm {
  private String myName;
  protected int currentLifePoints;
  protected int attackStrength;
  protected Weapon weapon;
  protected int col = 1;
  protected int row = 1;
  int speed = 0, up = 1, left = 2, down = 3, right = 4, direction = 0;

  Environment environment = Environment.getEnvironment(row, col);

  /**
   * Create an instance
   *
   * @param name   the name of the life form
   * @param points the current starting life points of the life form
   */
  public LifeForm(String name, int points) throws EnvironmentException {
    myName = name;
    currentLifePoints = points;
  }

  /**
   * @param name
   * @param points
   * @param attack
   */
  public LifeForm(String name, int points, int attack) throws EnvironmentException {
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
   * Allows a LifeForm to attack a different LifeForm.
   *
   * @param opponent
   * @param distance
   * @throws WeaponException
   */
  public void attack(LifeForm opponent, int distance) throws WeaponException {
    if (this.getCurrentLifePoints() == 0) {
      opponent.takeHit(0);
    } else {
      if ((weapon == null) && (distance <= 5)) {
        opponent.takeHit(this.getAttackStrength());
      } else {
        if ((weapon != null) && (weapon.getCurrentAmmo() > 0)) {
          int damage = weapon.fire(distance);
          opponent.takeHit(damage);
        } else {
          if ((weapon != null) && (weapon.getCurrentAmmo() == 0) && (distance <= 5)) {
            opponent.takeHit(this.getAttackStrength());
          }
        }
      }
    }
  }

  /**
   * Has a LifeForm pick up a weapon if it is not already holding one
   *
   * @param weapon
   * @return
   */
  public boolean pickUpWeapon(Weapon weapon) {
    if (this.weapon == null) {
      this.weapon = weapon;
      return true;
    } else {
      return false;
    }
  }

  /**
   * If a LifeForm is holding a weapon it will drop it
   *
   * @return weapon it is holding
   */
  public Weapon dropWeapon() {
    Weapon droppedWeapon = weapon;
    weapon = null;
    return droppedWeapon;
  }

  /**
   * returns true is LifeForm has a weapon, False if not holding weapon
   *
   * @return
   */
  public boolean hasWeapon() {
    if (weapon != null) {
      return true;
    }
    return false;
  }

  public int getCol() {
    return col;
  }

  public int getRow() {
    return row;
  }

  /**
   * Sets a lifeforms location in the environment
   *
   * @param col
   * @param row
   */
  public void setLocation(int row, int col) {
    if ((row > -1) && (col > -1)) {
      this.col = col;
      this.row = row;
    }
  }

  public Weapon getWeapon() {
    return weapon;
  }

  public int getDirection() {
    return direction;
  }

  public void moveUp() {
    direction = 1;
  }

  public void moveDown() {
    direction = 3;
  }

  public void moveLeft() {
    direction = 2;
  }

  public void moveRight() {
    direction = 4;
  }

  public void move(LifeForm entity) {
    int directionY = this.getRow();
    int directionX = this.getCol();


    environment.removeLifeForm(row, col);
    switch (direction) {
      case 1:
        directionY -= speed;
        System.out.println("Moving North");
        break;
      case 2:
        directionX -= speed;
        System.out.println("Moving West");
        break;
      case 3:
        directionY += speed;
        System.out.println("Moving South");
        break;
      case 4:
        directionX += speed;
        System.out.println("Moving East");

    }
    environment.addLifeForm(entity, directionY, directionX);
    entity.setLocation(directionY, directionX);

  }
}
