package lifeform;

import environment.Environment;
import exceptions.EnvironmentException;
import exceptions.WeaponException;
import weapon.Weapon;


/**
 * Keeps track of the information associated with a simple life form.
 * Also provides the functionality related to the life form.
 */
public abstract class LifeForm {
  private final String myName;
  protected int currentLifePoints;
  protected int attackStrength;
  protected Weapon weapon;
  protected int col = 1;
  protected int row = 1;
  int speed = 0, direction = 1;

  Environment env = Environment.getEnvironment(row, col);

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
   * @param name   of lifeforms
   * @param points health
   * @param attack attack power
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
   * @param damage attack power
   */
  public void takeHit(int damage) {
    if (damage >= currentLifePoints) {
      currentLifePoints = 0;
    } else {
      currentLifePoints -= damage;
    }
    System.out.println(getName()+" took "+damage+" damage. Remaining health: "+currentLifePoints);

    try {
      Environment.getEnvironment(10, 10).notifyObservers(getRow(), getCol());
      System.out.println("Observers notified for (" + getRow() + ", " + getCol() + ")");
    } catch (EnvironmentException e) {
      e.printStackTrace();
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
   * @param opponent lifeforms opponent
   * @param distance distance between opponent and target
   * @throws WeaponException exception
   */
  public void attack(LifeForm opponent, int distance) throws WeaponException {
    if (this.getCurrentLifePoints() == 0) {
      System.out.println(this.getName() + " is dead and cannot attack.");
      return;
    }

    int damage;

    if (weapon == null && distance <= 5) {
      damage = this.getAttackStrength();
    } else if (weapon != null && weapon.getCurrentAmmo() > 0) {
      damage = weapon.fire(distance);
    } else if (weapon != null && weapon.getCurrentAmmo() != 0 && distance <= 5) {
      damage = this.getAttackStrength();
    } else {
      System.out.println("Attack failed: Target out of range or no ammo.");
      return;
    }
    opponent.takeHit(damage);
    System.out.println(this.getName() + " attacked " + opponent.getName() + " for " + getAttackStrength() + " damage.");

    try {
      Environment.getEnvironment(10, 10).notifyObservers(opponent.getRow(), opponent.getCol());
    } catch (EnvironmentException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Has a LifeForm pick up a weapon if it is not already holding one
   *
   * @param weapon the weapon were picking up
   * @return true if we picked up a weapon else false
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
  public Weapon dropWeapon(Environment env) {
    if (weapon != null) {
      Weapon droppedWeapon = weapon;
      weapon = null;

      // Add the weapon to the current cell
      int row = getRow();
      int col = getCol();
      boolean added = env.addWeapon(droppedWeapon, row, col);

      if (added) {
        System.out.println("Dropped weapon at cell (" + row + ", " + col + ").");
      } else {
        System.out.println("Failed to drop weapon: Cell is full.");
      }

      return droppedWeapon;
    }
    System.out.println("No weapon to drop.");
    return null;
  }

  /**
   * returns true is LifeForm has a weapon, False if not holding weapon
   *
   * @return checks if weapon is there or not
   */
  public boolean hasWeapon() {
    return weapon != null;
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
   * @param col column location
   * @param row row location
   */
  public void setLocation(int row, int col) {
    if (row < 0 || col < 0 || row >= env.getNumRows() || col >= env.getNumCols()) {
      System.out.println("Invalid location: (" + row + ", " + col + ")");
      return;
    }
    this.col = col;
    this.row = row;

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

  public void move() {
    int currentRow = this.getRow();
    int currentCol = this.getCol();
    int newRow = currentRow;
    int newCol = currentCol;

    //new position based on direction
    switch (direction) {
      case 1: // North
        newRow -= speed; // Move up
        System.out.println("Moving North");
        break;
      case 2: // West
        newCol -= speed; // Move left
        System.out.println("Moving West");
        break;
      case 3: // South
        newRow += speed; // Move down
        System.out.println("Moving South");
        break;
      case 4: // East
        newCol += speed; // Move right
        System.out.println("Moving East");
        break;
      default:
        System.out.println("Invalid direction");
        return;
    }
    newRow = Math.max(0, Math.min(newRow, env.getNumRows() - 1));
    newCol = Math.max(0, Math.min(newCol, env.getNumCols() - 1));

    //Check if the move is valid within the environment bounds
    if (newRow == currentRow && newCol == currentCol) {
      System.out.println("Move failed:out of bounds");
      return;
    }

    // Attempt to move the LifeForm in the environment
    env.removeLifeForm(currentRow, currentCol);
    boolean added = env.addLifeForm(this, newRow, newCol);

    if (added) {
      this.setLocation(newRow, newCol);
      env.notifyObservers(newRow, newCol);
      env.notifyObservers(currentRow, currentCol);
      System.out.println("Moved to:(" + newRow + "," + newCol + ")");
    } else {
      System.out.println("Move failed: cell occupied");
      // move to original position
      env.addLifeForm(this, currentRow, currentCol);
    }

  }
  public LifeForm findOpponent(LifeForm lf) {
    int row = lf.getRow();
    int col = lf.getCol();

    System.out.println("Finding opponent for " + lf.getName() + " at (" + row + ", " + col + ")");
    boolean isHuman = lf instanceof Human;
    int direction = lf.getDirection(); // Assuming directions: 1=North, 2=West, 3=South, 4=East

    LifeForm target = null;

    // Check only in the direction the LifeForm is facing
    switch (direction) {
      case 1: // North
        target = env.getLifeForm(row - 1, col);
        break;
      case 3: // South
        target = env.getLifeForm(row + 1, col);
        break;
      case 2: // West
        target = env.getLifeForm(row, col - 1);
        break;
      case 4: // East
        target = env.getLifeForm(row, col + 1);
        break;
      default:
        System.out.println("Invalid direction.");
        return null;
    }

    // Ensure the target is of the opposite type
    if (target != null && isHuman != (target instanceof Human)) {
      System.out.println("Opponent found in direction: " + target.getName());
      return target;
    }

    System.out.println("No opponent found in direction.");
    return null;
  }
}
