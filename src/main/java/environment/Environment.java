package environment;

import exceptions.EnvironmentException;
import lifeform.LifeForm;

public class Environment {
  Cell[][] cells;
  private static Environment e;

  /***
   * Singleton Milot
   * @param cols
   * @param rows
   * @throws EnvironmentException
   */
  public static Environment getEnvironment(int rows, int cols) throws EnvironmentException{
    if (rows <= 0 || cols <= 0) {
      throw new EnvironmentException("Environment can't be negative.");
    }
    if (e == null) {
      synchronized (Environment.class) {
        if (e == null) {
          e = new Environment(rows,cols);
        }
      }
    }
    return e;
  }

  private Environment(int rows, int cols) {
    cells = new Cell[rows][cols];
  }


  /**
   * Will return a LifeForm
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

  public void clearBoard() {
    e = null;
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
    if (cells[row][col] == null) {
      cells[row][col] = new Cell();
      cells[row][col].addLifeForm(entity);
      return true;
    }
    return false;
  }

  /**
   * Removes a LifeForm from a cell
   *
   * @param row
   * @param col
   */
  public void removeLifeForm(int row, int col) {
    if (cells[row][col] != null) {
      cells[row][col] = null;
    }
  }
}
