package environment;

import static org.junit.Assert.*;

import lifeform.LifeForm;

import lifeform.MockLifeForm;
import org.junit.Test;

/**
 * The test cases for the cell class
 */
public class TestCell {
  /**
   * At initialization, the Cell should be empty and not contain a
   * LifeForm.
   */
  @Test
  public void testInitialization() {
    Cell cell = new Cell();
    assertNull(cell.getLifeForm());
  }

  /**
   * Checks to see if we change the LifeForm held by the Cell that
   * getLifeForm properly responds to this change.
   */
  @Test
  public void testAddLifeForm() {
    LifeForm bob = new MockLifeForm("Bob", 40);
    LifeForm fred = new MockLifeForm("Fred", 40);
    Cell cell = new Cell();
// The cell is empty so this should work.
    boolean success = cell.addLifeForm(bob);
    assertTrue(success);
    assertEquals(bob, cell.getLifeForm());
// The cell is not empty so this should fail.
    success = cell.addLifeForm(fred);
    assertFalse(success);
    assertEquals(bob, cell.getLifeForm());
  }

  @Test
  public void testAddLifeForm2() {
    LifeForm alice = new MockLifeForm("Alice", 50);
    Cell cell = new Cell();
    cell.addLifeForm(alice);
    assertEquals(alice, cell.getLifeForm());
  }

  @Test
  public void testAddLifeFormIfFull() {
    LifeForm bob = new MockLifeForm("Bob", 40);
    LifeForm fred = new MockLifeForm("Fred", 40);
    Cell cell = new Cell();
    boolean t = cell.addLifeForm(bob);
    assertTrue(t);
    boolean f = cell.addLifeForm(fred);
    assertFalse(f);
  }

  @Test
  public void testRemoveLifeForm() {
    LifeForm bob = new MockLifeForm("Bob", 40);
    Cell cell = new Cell();
    cell.addLifeForm(bob);
    assertEquals(bob, cell.getLifeForm());
    cell.removeLifeForm();
    assertNull(cell.getLifeForm());
  }

  @Test
  public void testInitializationNewCell() {

  }
}
