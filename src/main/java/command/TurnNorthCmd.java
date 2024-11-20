package command;

import lifeform.LifeForm;

public class TurnNorthCmd implements Command {
  LifeForm lifeform;
  public TurnNorthCmd(LifeForm l) {
    lifeform = l;
  }
  public void execute() {
    lifeform.moveUp();
  }
}
