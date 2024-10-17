package weapon;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class TestPistol {

  @Test
  public void testFireDistance() throws WeaponException {
    Pistol pistol = new Pistol();
    assertEquals(10,pistol.getCurrentAmmo());
    assertEquals(2, pistol.getRateOfFire());
    assertEquals(10, pistol.getBaseDamage());
    assertEquals(10, pistol.fire(10));
  }

  @Test
  public void testFireDistanceTwo() throws WeaponException {
    Pistol pistol = new Pistol();
    assertEquals(10,pistol.getCurrentAmmo());
    assertEquals(2, pistol.getRateOfFire());
    assertEquals(10, pistol.getBaseDamage());
    assertEquals(11, pistol.fire(4));

  }

  @Test
  public void testFireDistanceThree() throws WeaponException {
    Pistol pistol = new Pistol();

    assertEquals(4, pistol.fire(40));

  }


}
