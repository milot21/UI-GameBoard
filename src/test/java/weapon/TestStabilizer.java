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
  public void testChainGunStabilizer() throws WeaponException{
    ChainGun chain = new ChainGun();
    Stabilizer stable = new Stabilizer(chain);
    assertEquals(18, stable.fire(10));
  }
  @Test
  public void testPistolStabilizer() throws WeaponException{
    Pistol pistol = new Pistol();
    Stabilizer stable = new Stabilizer(pistol);
    assertEquals(12, stable.fire(10));
  }
}
