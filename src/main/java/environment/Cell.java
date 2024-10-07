package environment;

import lifeform.LifeForm;

/**
 * A Cell that can hold a LifeForm
 */
public class Cell {
  LifeForm entity;

  /**
   * @return the LifeForm in this Cell.
   */
  public LifeForm getLifeForm() {
    return entity;
  }

  /**
   * Tries to add the LifeForm to the Cell. Will not add if a
   * LifeForm is already present.
   *
   * @param entity the lifeform held in the cell
   * @return true if the LifeForm was added to the Cell, false otherwise.
   */
  public boolean addLifeForm(LifeForm entity) {
    if (this.entity == null) {
      this.entity = entity;
      return true;
    } else {
      return false;
    }
  }

  public void removeLifeForm() {
    this.entity = null;
  }
}
