package weapon;

import exceptions.WeaponException;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestPowerBooster {
  @Test
  public void testPlasmaBooster() throws WeaponException {
    PlasmaCannon plasma = new PlasmaCannon();
    PowerBooster boost = new PowerBooster(plasma);
    assertEquals(100, boost.fire(10));
  }
  @Test
  public void testChainGunBooster() throws WeaponException{
    ChainGun chain = new ChainGun();
    PowerBooster boost = new PowerBooster(chain);
    assertEquals(30, boost.fire(10));
  }
  @Test
  public void testPistolBooster() throws WeaponException{
    ChainGun chain = new ChainGun();
    PowerBooster boost = new PowerBooster(chain);
    assertEquals(20, boost.fire(10));
  }

}
