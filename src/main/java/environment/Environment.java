package environment;

import exceptions.EnvironmentException;
import lifeform.LifeForm;
import weapon.Weapon;

import java.util.ArrayList;
import java.util.List;

public class Environment {
  Cell[][] cells;
  private static volatile Environment e;
  private final List<EnvironmentObserver> obs = new ArrayList<>();
  private LifeForm lifeformSelected;
  private Cell cellSelected;

  /***
   * Singleton Milot
   * @param cols environment
   * @param rows environment
   * @throws EnvironmentException exception
   */
  public static Environment getEnvironment(int rows, int cols) throws EnvironmentException {
    if (rows <= 0 || cols <= 0) {
      throw new EnvironmentException("Environment can't be negative.");
    }
    if (e == null) {
      synchronized (Environment.class) {
        if (e == null) {
          e = new Environment(rows, cols);
        }
      }
    }
    return e;
  }

  private Environment(int rows, int cols) {
    cells = new Cell[rows][cols];
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < cols; j++) {
        cells[i][j] = new Cell();
      }
    }
  }

  public void addObserver(EnvironmentObserver o) {
    obs.add(o);
  }

  public void removeObserver(EnvironmentObserver o) {
    obs.remove(o);
  }

  public void notifyObservers(int row, int col) {
    for (EnvironmentObserver o : obs) {
      o.updateCell(row, col);
    }
  }

  private void notifyAllObserver() {
    for (EnvironmentObserver o : obs) {
      o.updateAll();
    }
  }

  /**
   * Will return a LifeForm
   *
   * @param row
   * @param col
   * @return
   */
  public LifeForm getLifeForm(int row, int col) {
    if (cells[row][col] == null) {
      return null;
    }
    return cells[row][col].getLifeForm();
  }

  /**
   * clears the lifeForms out the board
   * clears the weapons off the board
   */

  public void clearBoard() {
    for (int row = 0; row < e.getNumRows(); row++) {
      for (int col = 0; col < e.getNumCols(); col++) {
        removeLifeForm(row, col);
        Weapon[] weaponsInCell = getWeapons(row, col);
        for (Weapon weapon : weaponsInCell) {
          removeWeapon(weapon, row, col);
        }
      }
    }
    notifyAllObserver();
  }

  /**
   * Adds a LifeForm to a call. Returns true is LifeForm was added
   * and returns false if LifeForm was not added
   *
   * @param entity
   * @param row
   * @param col
   * @return
   */
  public boolean addLifeForm(LifeForm entity, int row, int col) {
    boolean added = cells[row][col].addLifeForm(entity);
    if (added) {
      System.out.println("added LifeForm at (" + row + "," + col + ")"); //show that it adds on terminal
      notifyObservers(row, col); // Notify observers of the change
    }
    return added;
  }


  /**
   * Removes a LifeForm from a cell
   *
   * @param row rows that lifeform is in
   * @param col column
   */
  public void removeLifeForm(int row, int col) {
    if (cells[row][col] != null) {
      System.out.println("removing LifeForm at(" + row + "," + col + ")"); // show that it removes on terminal
      cells[row][col].removeLifeForm();
      notifyObservers(row, col);
    }
  }

  public boolean addWeapon(Weapon weapon, int row, int col) {
    return cells[row][col].addWeapon(weapon);
  }

  /**
   * Removes a weapon
   *
   * @param weapon
   * @param row
   * @param col
   * @return
   */
  public Weapon removeWeapon(Weapon weapon, int row, int col) {
    if (cells[row][col] == null) {
      return null;
    }
    return cells[row][col].removeWeapon(weapon);
  }

  public int getNumCols() {
    return cells[0].length;
  }

  public int getNumRows() {
    return cells.length;
  }

  /**
   * Returns weapon in a certain cell
   *
   * @param row
   * @param col
   * @return
   */
  public Weapon[] getWeapons(int row, int col) {
    if (cells[row][col] == null) {
      return new Weapon[0];
    }

    Weapon weapon1 = cells[row][col].getWeapon1();
    Weapon weapon2 = cells[row][col].getWeapon2();
    if (weapon1 != null && weapon2 != null) {
      return new Weapon[]{weapon1, weapon2};
    } else if (weapon1 != null) {
      return new Weapon[]{weapon1};
    } else if (weapon2 != null) {
      return new Weapon[]{weapon2};
    }
    return new Weapon[0];
  }

  /**
   * Calculates the distance between two cells
   *
   * @param row1
   * @param col1
   * @param row2
   * @param col2
   * @return
   * @throws EnvironmentException
   */
  public double getDistance(int row1, int col1, int row2, int col2) throws EnvironmentException {
    if (row1 < 0 || row2 < 0 || col1 < 0 || col2 < 0) {
      throw new EnvironmentException("Position can't be negative");
    }
    double xDistance = Math.abs(col1 - col2) * 5;
    double yDistance = Math.abs(row1 - row2) * 5;
    return Math.sqrt(xDistance * xDistance + yDistance * yDistance);
  }

  /**
   * Calculates distance between two lifeforms
   *
   * @param lifeform1
   * @param lifeform2
   * @return
   */
  public double getDistance(LifeForm lifeform1, LifeForm lifeform2) {
    double xDistance = Math.abs(lifeform1.getCol() - lifeform2.getCol()) * 5;
    double yDistance = Math.abs(lifeform1.getRow() - lifeform2.getRow()) * 5;
    return Math.sqrt(xDistance * xDistance + yDistance * yDistance);
  }

  public boolean moveIsLegal(LifeForm entity, int row, int col) {
    return addLifeForm(entity, row, col) && row < cells.length && col <= getNumCols();
  }

  public void setLifeFormSelected(LifeForm l) {
    lifeformSelected = l;
  }

  public LifeForm getLifeFormSelected() {
    return lifeformSelected;
  }

  public void setCellSelected(int row, int col) {
    cellSelected = cells[row][col];
  }

  public Cell getCellSelected() {
    return cellSelected;
  }


  public LifeForm findOpponent(LifeForm lf) {
    int row = lf.getRow();
    int col = lf.getCol();

    // Check adjacent cells for opponents
    LifeForm opponent = null;
    if ((opponent = e.getLifeForm(row - 1, col)) != null) {
      System.out.println("Opponent found in North cell.");
    } else if ((opponent = e.getLifeForm(row + 1, col)) != null) {
      System.out.println("Opponent found in South cell.");
    } else if ((opponent = e.getLifeForm(row, col - 1)) != null) {
      System.out.println("Opponent found in West cell.");
    } else if ((opponent = e.getLifeForm(row, col + 1)) != null) {
      System.out.println("Opponent found in East cell.");
    } else {
      System.out.println("No opponent found.");
    }

    return opponent;

  }
}