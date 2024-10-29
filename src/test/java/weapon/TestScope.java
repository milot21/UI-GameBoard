package weapon;

import exceptions.WeaponException;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestScope {
  @Test
  public void testPlasmaScope() throws WeaponException {
    PlasmaCannon scope = new PlasmaCannon();
    Scope stable = new Scope(scope);
    assertEquals(87, stable.fire(10));
  }
  @Test
  public void testChainGunScope() throws WeaponException{
    ChainGun chain = new ChainGun();
    Scope scope = new Scope(chain);
    assertEquals(27, scope.fire(10));
  }
  @Test
  public void testPistolScope() throws WeaponException{
    Pistol pistol = new Pistol();
    Scope scope = new Scope(pistol);
    assertEquals(18, scope.fire(10));
  }
}
