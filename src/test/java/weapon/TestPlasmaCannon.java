package weapon;

import exceptions.WeaponException;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
/**
 * @author Milot Kajtazi
 */
public class TestPlasmaCannon {

  @Test
  public void testPlasmaCannonFire() throws WeaponException {
    PlasmaCannon plasma = new PlasmaCannon();
    assertEquals(4,plasma.getMaxAmmo());
    assertEquals(4, plasma.getCurrentAmmo());
    assertEquals(1, plasma.getRateOfFire());
    assertEquals(50, plasma.getBaseDamage());
    assertEquals(50, plasma.fire(1));

  }

  @Test
  public void testPlasmaCannonFire2() throws WeaponException {
    PlasmaCannon plasma = new PlasmaCannon();
    assertEquals(50, plasma.fire(10));
    assertEquals(3,plasma.getCurrentAmmo());
    plasma.setShotsLeft(1);
    assertEquals(37, plasma.fire(30));
    plasma.reload();
    assertEquals(4, plasma.getCurrentAmmo());
  }

  @Test
  public void testShotsLeft() throws WeaponException {
    PlasmaCannon pc = new PlasmaCannon();
    assertEquals(pc.getRateOfFire(), pc.getShotsLeft());
  }

}
