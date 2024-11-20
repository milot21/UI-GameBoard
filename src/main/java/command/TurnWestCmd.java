package command;

import lifeform.LifeForm;

public class TurnWestCmd {
  LifeForm lifeform;
  public TurnWestCmd(LifeForm l) {
    lifeform = l;
  }
  public void execute() {
    lifeform.moveLeft();
  }
}
