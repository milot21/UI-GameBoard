package command;

import environment.Environment;
import exceptions.WeaponException;
import lifeform.LifeForm;

public class AttackCmd implements Command {
  LifeForm attacker;
  Environment env;
  int distance;

  public AttackCmd (LifeForm a, int d, Environment e) {
    attacker = a;
    env = e;
    distance = d;
  }
  public void execute() throws WeaponException {
    LifeForm opponent = env.findOpponent(attacker);

    if (opponent != null) {
      // Calculating distance dynamically
      int distance = (int) env.getDistance(attacker, opponent);
      // Executing the attack
      attacker.attack(opponent, distance);
      env.notifyObservers(attacker.getRow(),attacker.getCol());

      System.out.println("Attacked " + opponent.getName() + "! Remaining health: " + opponent.getCurrentLifePoints());
    } else {
      System.out.println("No opponent in range to attack.");
    }
  }
}
