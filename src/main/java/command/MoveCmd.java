package command;

import lifeform.LifeForm;

public class MoveCmd {
  LifeForm lifeform;
  public MoveCmd(LifeForm l) {
    lifeform = l;
  }
  public void execute() {
    lifeform.move(lifeform);
  }
}
