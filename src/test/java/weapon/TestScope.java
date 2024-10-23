package weapon;

import exceptions.WeaponException;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestScope {

  @Test
  public void testPistolScope() throws WeaponException {
    Pistol pistol = new Pistol();
    Scope scope = new Scope(pistol);
    assertEquals(18, scope.fire(10));
  }

  @Test
  public void testPistolScope2() throws WeaponException {
    Pistol pistol = new Pistol();
    Scope s = new Scope(pistol);
    Scope s2 = new Scope(s);
    assertEquals(33, s2.fire(10));
  }

  @Test
  public void testChainGunBoosterScope() throws WeaponException {
    ChainGun chain = new ChainGun();
    PowerBooster p = new PowerBooster(chain);
    Scope s = new Scope(p);
    assertEquals(7, s.fire(10));
  }

  @Test
  public void testPlasmaStabilizerScope() throws WeaponException {
    PlasmaCannon p = new PlasmaCannon();
    Stabilizer st = new Stabilizer(p);
    Scope s = new Scope(st);
    assertEquals(111, s.fire(10));
  }
}
