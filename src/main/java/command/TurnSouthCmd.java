package command;

import lifeform.LifeForm;

public class TurnSouthCmd {
  LifeForm lifeform;
  public TurnSouthCmd(LifeForm l) {
    lifeform = l;
  }
  public void execute() {
    lifeform.moveDown();
  }
}
