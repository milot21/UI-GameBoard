package weapon;

import org.junit.Test;

public class TestChainGun {
  @Test
  public void InitCG() throws WeaponException {
    ChainGun cg = new ChainGun();
    cg.fire(1);
  }
}
