package environment;

import exceptions.EnvironmentException;
import exceptions.RecoveryRateException;
import lifeform.Alien;
import lifeform.Human;
import lifeform.LifeForm;
import lifeform.MockLifeForm;
import org.junit.Test;
import static org.junit.Assert.*;

public class TestEnvironment {

  @Test
  public void testInitializeSingletonEnvironment() throws EnvironmentException, RecoveryRateException {
    Environment e = Environment.getEnvironment(100,100);
    Human Milot = new Human("Milot", 100, 40);
    //assertEquals(100, e.getNumCols());
    e.addLifeForm(Milot, 99, 99);

    assertEquals(e.getLifeForm(99,99), Milot);
    Alien alien = new Alien("Buzz", 100);
    e.addLifeForm(alien, 1,1);
    assertEquals(e.getLifeForm(1,1), alien);
    e.clearBoard();
    assertEquals(e.getLifeForm(1,1), null );
    assertEquals(e.getNumCols(), 100);
    assertEquals(e.getNumRows(), 100);


  }

  /////////////////////////////////////////////////////////
  //Singleton Tests Above
  /////////////////////////////////////////////////////////
  @Test
  public void testEnvironmentInitialization() throws EnvironmentException {
    Environment e = Environment.getEnvironment(1, 1);
    e.getLifeForm(1, 0);
    assertNull(e.getLifeForm(1, 0));
  }

  @Test
  public void testAddLifeForm() throws EnvironmentException{
    Environment e = Environment.getEnvironment(2, 3);
    LifeForm bob = new MockLifeForm("bob", 20);
    e.addLifeForm(bob, 1, 2);
    assertEquals(bob, e.getLifeForm(1, 2));
  }

  @Test
  public void testAddToFull() throws EnvironmentException{
    Environment e =  Environment.getEnvironment(1, 2);
    LifeForm bob = new MockLifeForm("bob", 20);
    LifeForm fred = new MockLifeForm("fred", 20);
    LifeForm john = new MockLifeForm("john", 20);
    e.addLifeForm(bob, 0, 0);
    e.addLifeForm(fred, 0, 1);
    e.addLifeForm(john, 0, 1);
    assertFalse(e.addLifeForm(john, 0, 1));
  }

  @Test
  public void testAddToExistingCell() throws EnvironmentException{
    Environment e =  Environment.getEnvironment(2, 2);
    LifeForm alice = new MockLifeForm("alice", 40);
    LifeForm fred = new MockLifeForm("fred", 60);
    e.addLifeForm(alice, 0, 0);
    e.addLifeForm(fred, 0, 0);
  }

  @Test
  public void testRemoveLifeForm() throws EnvironmentException{
    Environment e =  Environment.getEnvironment(2, 3);
    LifeForm bob = new MockLifeForm("bob", 20);
    e.addLifeForm(bob, 1, 2);
    assertEquals(bob, e.getLifeForm(1, 2));
    e.removeLifeForm(1, 2);
    assertNull(e.getLifeForm(1, 2));
  }

  @Test
  public void testRemoveLifeForm2() throws EnvironmentException{
    Environment e = Environment.getEnvironment(2, 3);
    LifeForm bob = new MockLifeForm("bob", 20);
    LifeForm fred = new MockLifeForm("fred", 20);
    e.addLifeForm(bob, 1, 1);
    assertEquals(bob, e.getLifeForm(1, 1));
    e.addLifeForm(fred, 1, 2);
    assertEquals(fred, e.getLifeForm(1, 2));
    e.removeLifeForm(1, 1);
    assertNull(e.getLifeForm(1, 1));
  }
}
