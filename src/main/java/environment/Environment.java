package environment;

import lifeform.LifeForm;

public class Environment {
  Cell[][] cells;

  public Environment(int rows, int cols) {
    cells = new Cell[rows][cols];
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
