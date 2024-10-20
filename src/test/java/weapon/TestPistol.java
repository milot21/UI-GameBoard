package weapon;

import exceptions.WeaponException;
import gameplay.SimpleTimer;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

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

  @Test
  public void testShotsLeft() throws WeaponException {
    Pistol p = new Pistol();
    SimpleTimer timer = new SimpleTimer(100);
    timer.addTimeObserver(p);
    assertEquals(p.getRateOfFire(), p.getShotsLeft());//check if shotsleft= rateoffire

    for (int i = 0; i < p.getRateOfFire(); i++) {
      assertNotEquals(0, p.fire(20));//firing within range deals damage
      assertEquals(p.getRateOfFire() - (i + 1), p.getShotsLeft());//check if shots are decrementing
    }
    assertEquals(0, p.fire(20));

    timer.run();

    assertEquals(p.getRateOfFire(), p.getShotsLeft());  // Reset to max shots
    assertNotEquals(0, p.fire(20));
  }


}
