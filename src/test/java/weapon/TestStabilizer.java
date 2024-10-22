package weapon;

import exceptions.AttachmentException;
import exceptions.WeaponException;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestStabilizer {

  @Test
  public void testPlasmaStabilizer() throws WeaponException {
    PlasmaCannon plasma = new PlasmaCannon();
    Stabilizer stable = new Stabilizer(plasma);
    assertEquals(62, stable.fire(10));
  }

  @Test
  public void testPlasmaStabilizer2() throws WeaponException {
    PlasmaCannon plasma = new PlasmaCannon();
    Stabilizer s = new Stabilizer(plasma);
    Stabilizer s2 = new Stabilizer(s);
    assertEquals(77, s2.fire(10));
  }

  @Test
  public void testPistolScopeStabilizer() throws WeaponException {
    Pistol pistol = new Pistol();
    Scope s = new Scope(pistol);
    Stabilizer stable = new Stabilizer(s);
    assertEquals(22, stable.fire(10));
  }

  @Test
  public void testChainGunBoosterStabilizer() throws WeaponException {
    ChainGun chain = new ChainGun();
    PowerBooster p = new PowerBooster(chain);
    Stabilizer stable = new Stabilizer(p);
    assertEquals(5, stable.fire(10));
  }
}
