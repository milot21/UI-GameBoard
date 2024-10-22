package weapon;

import exceptions.WeaponException;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestPowerBooster {

  @Test
  public void testChainGunBooster() throws WeaponException {
    ChainGun chain = new ChainGun();
    PowerBooster boost = new PowerBooster(chain);
    assertEquals(4, boost.fire(10));
  }

  @Test
  public void testPistolScopeBooster() throws WeaponException {
    Pistol p = new Pistol();
    Scope s = new Scope(p);
    PowerBooster boost = new PowerBooster(s);
    assertEquals(36, boost.fire(10));
  }

  @Test
  public void testChainGunBooster2() throws WeaponException {
    ChainGun chain = new ChainGun();
    PowerBooster boost = new PowerBooster(chain);
    PowerBooster boost2 = new PowerBooster(boost);
    assertEquals(8, boost2.fire(10));
  }

  @Test
  public void testPlasmaStabilizerBooster() throws WeaponException {
    PlasmaCannon plasma = new PlasmaCannon();
    Stabilizer s = new Stabilizer(plasma);
    PowerBooster boost = new PowerBooster(s);
    assertEquals(124, boost.fire(10));
  }

}
