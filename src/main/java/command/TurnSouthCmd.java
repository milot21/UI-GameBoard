package command;

import lifeform.LifeForm;

public class TurnSouthCmd implements Command {
  LifeForm lifeform;
  public TurnSouthCmd(LifeForm l) {
    lifeform = l;
  }
  public void execute() {
    lifeform.moveDown();
  }
}
