package weapon;

import exceptions.WeaponException;
import gameplay.TimerObserver;

/**
 * @author milot
 */

public interface Weapon extends TimerObserver {

  int fire(int distance) throws WeaponException;

  int getBaseDamage();

  int getCurrentAmmo();

  int getMaxAmmo();

  int getMaxRange();

  int getNumAttachments();

  int getRateOfFire();

  int getShotsLeft();

  void reload();

  String toString();
}
