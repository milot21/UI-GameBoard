package weapon;

import exceptions.WeaponException;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestChainGun {

  @Test
  public void testFireDistance() throws WeaponException {
    ChainGun cg = new ChainGun();
    assertEquals(4,cg.getCurrentAmmo());
    assertEquals(1, cg.getRateOfFire());
    assertEquals(50, cg.getBaseDamage());
    assertEquals(8, cg.fire(10));
  }
  @Test
  public void testFireDistanceTwo() throws WeaponException {
    ChainGun cg = new ChainGun();
    assertEquals(50, cg.fire(60));
  }
  @Test
  public void testFireDistanceThree() throws WeaponException {
    ChainGun cg = new ChainGun();
    assertEquals(7, cg.fire(8.4));
    assertEquals(3, cg.getCurrentAmmo());
  }
  @Test
  public void testShotsLeft() throws WeaponException {
    ChainGun cg = new ChainGun();
    assertEquals(cg.getRateOfFire(), cg.getShotsLeft());
  }
}
