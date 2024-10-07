package environment;

import lifeform.LifeForm;

import lifeform.MockLifeForm;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestEnvironment {

  @Test
  public void testEnvironmentInitialization() {
    Environment e = new Environment(1, 1);
    e.getLifeForm(0, 0);
    assertNull(e.getLifeForm(0, 0));
  }

  @Test
  public void testAddLifeForm() {
    Environment e = new Environment(2, 3);
    LifeForm bob = new MockLifeForm("bob", 20);
    e.addLifeForm(bob, 1, 2);
    assertEquals(bob, e.getLifeForm(1, 2));
  }

  @Test
  public void testAddToFull() {
    Environment e = new Environment(1, 2);
    LifeForm bob = new MockLifeForm("bob", 20);
    LifeForm fred = new MockLifeForm("fred", 20);
    LifeForm john = new MockLifeForm("john", 20);
    e.addLifeForm(bob, 0, 0);
    e.addLifeForm(fred, 0, 1);
    e.addLifeForm(john, 0, 1);
    assertFalse(e.addLifeForm(john, 0, 1));
  }

  @Test
  public void testAddToExistingCell() {
    Environment e = new Environment(2, 2);
    LifeForm alice = new MockLifeForm("alice", 40);
    LifeForm fred = new MockLifeForm("fred", 60);
    e.addLifeForm(alice, 0, 0);
    e.addLifeForm(fred, 0, 0);
  }

  @Test
  public void testRemoveLifeForm() {
    Environment e = new Environment(2, 3);
    LifeForm bob = new MockLifeForm("bob", 20);
    e.addLifeForm(bob, 1, 2);
    assertEquals(bob, e.getLifeForm(1, 2));
    e.removeLifeForm(1, 2);
    assertNull(e.getLifeForm(1, 2));
  }

  @Test
  public void testRemoveLifeForm2() {
    Environment e = new Environment(2, 3);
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
