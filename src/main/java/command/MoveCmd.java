package command;

import lifeform.LifeForm;

public class MoveCmd implements Command {
  LifeForm lifeform;
  public MoveCmd(LifeForm l) {
    lifeform = l;
  }
  public void execute() {
    lifeform.move(lifeform);
  }
}
