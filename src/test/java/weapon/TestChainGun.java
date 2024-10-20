package weapon;

import exceptions.WeaponException;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestChainGun {

  @Test
  public void testFireDistance() throws WeaponException {
    ChainGun cg = new ChainGun();
    assertEquals(40,cg.getCurrentAmmo());
    assertEquals(4, cg.getRateOfFire());
    assertEquals(15, cg.getBaseDamage());
    assertEquals(2, cg.fire(10));
  }

  @Test
  public void testFireDistanceTwo() throws WeaponException {
    ChainGun cg = new ChainGun();
    assertEquals(15, cg.fire(60));
  }

  @Test
  public void testFireDistanceThree() throws WeaponException {
    ChainGun cg = new ChainGun();
    assertEquals(2, cg.fire(8.4));
    assertEquals(39, cg.getCurrentAmmo());
  }

  @Test
  public void testShotsLeft() throws WeaponException {
    ChainGun cg = new ChainGun();
    assertEquals(cg.getRateOfFire(), cg.getShotsLeft());
  }
}
