package command;

import exceptions.WeaponException;
import lifeform.LifeForm;

public class AttackCmd implements Command {
  LifeForm lifeform;
  LifeForm opponent;
  int distance;

  public AttackCmd (LifeForm l, LifeForm o, int d) {
    lifeform = l;
    opponent = o;
    distance = d;
  }
  public void execute() throws WeaponException {
    lifeform.attack(opponent, distance);
  }
}
