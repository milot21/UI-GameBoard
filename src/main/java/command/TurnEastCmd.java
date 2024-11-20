package command;

import lifeform.LifeForm;

public class TurnEastCmd implements Command {
  LifeForm lifeform;
  public TurnEastCmd(LifeForm l) {
    lifeform = l;
  }
  public void execute() {
    lifeform.moveRight();
  }
}
