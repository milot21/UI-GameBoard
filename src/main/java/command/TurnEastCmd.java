package command;

import lifeform.LifeForm;

public class TurnEastCmd {
  LifeForm lifeform;
  public TurnEastCmd(LifeForm l) {
    lifeform = l;
  }
  public void execute() {
    lifeform.moveRight();
  }
}
