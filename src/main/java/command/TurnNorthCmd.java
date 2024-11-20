package command;

import lifeform.LifeForm;

public class TurnNorthCmd {
  LifeForm lifeform;
  public TurnNorthCmd(LifeForm l) {
    lifeform = l;
  }
  public void execute() {
    lifeform.moveUp();
  }
}
