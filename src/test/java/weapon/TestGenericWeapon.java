package weapon;

import exceptions.WeaponException;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestGenericWeapon {
  @Test
  public void testConsumesAmmo() throws WeaponException {
    MockWeapon gun = new MockWeapon();
    gun.fire(1);
    assertEquals(9, gun.getCurrentAmmo());
  }

  @Test
  public void testRateOfFire() throws WeaponException {
    MockWeapon gun = new MockWeapon();
    gun.fire(1);
    gun.fire(1);
    gun.fire(1);
    assertEquals(0, gun.fire(1));
  }

  @Test
  public void testReload() throws WeaponException {
    MockWeapon gun = new MockWeapon();
    gun.fire(1);
    assertEquals(9, gun.getCurrentAmmo());
    gun.reload();
    assertEquals(10, gun.getCurrentAmmo());
  }

  @Test
  public void testNoAmmoNoDamage() throws WeaponException {
    MockWeapon gun = new MockWeapon();
    gun.setCurrentAmmo(0);
    assertEquals(0, gun.fire(1));
  }

  @Test
  public void testOutOfRange() throws WeaponException {
    MockWeapon gun = new MockWeapon();
    assertEquals(0, gun.fire(11));
    assertEquals(9, gun.getCurrentAmmo());
    assertEquals(2, gun.getShotsLeft());
  }
}
