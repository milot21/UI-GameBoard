package environment;

import static org.junit.Assert.*;

import exceptions.EnvironmentException;
import lifeform.LifeForm;

import lifeform.MockLifeForm;
import org.junit.Test;
import weapon.MockWeapon;

/**
 * The test cases for the cell class
 */
public class TestCell {
  @Test
  public void testCellInitialization() {
    Cell cell = new Cell();
    assertNull(cell.getLifeForm());
  }
  @Test
  public void testAddWeapon() {
    MockWeapon weapon1 = new MockWeapon();
    MockWeapon weapon2 = new MockWeapon();
    Cell cell = new Cell();
    boolean success = cell.addWeapon(weapon1);
    assertTrue(success);
    boolean fail = cell.addWeapon(weapon1);
    assertFalse(fail);
    boolean success2 = cell.addWeapon(weapon2);
    assertTrue(success2);
    boolean fail2 = cell.addWeapon(weapon2);
    assertFalse(fail2);
  }
  @Test
  public void testRemoveWeapon(){
    MockWeapon weapon1 = new MockWeapon();
    MockWeapon weapon2 = new MockWeapon();
    Cell cell = new Cell();
    cell.addWeapon(weapon1);
    cell.addWeapon(weapon2);
    assertEquals(weapon1, cell.getWeapon1());
    assertEquals(weapon2, cell.getWeapon2());
  }
  @Test
  public void testCellIsFull(){
    Cell cell = new Cell();
    MockWeapon weapon1 = new MockWeapon();
    MockWeapon weapon2 = new MockWeapon();
    MockWeapon weapon3 = new MockWeapon();
    boolean success = cell.addWeapon(weapon1);
    assertTrue(success);
    boolean success2 = cell.addWeapon(weapon2);
    assertTrue(success2);
    boolean failure = cell.addWeapon(weapon3);
    assertFalse(failure);
  }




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
  public void testAddLifeForm() throws EnvironmentException {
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
  public void testAddLifeForm2() throws EnvironmentException {
    LifeForm alice = new MockLifeForm("Alice", 50);
    Cell cell = new Cell();
    cell.addLifeForm(alice);
    assertEquals(alice, cell.getLifeForm());
  }

  @Test
  public void testAddLifeFormIfFull() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40);
    LifeForm fred = new MockLifeForm("Fred", 40);
    Cell cell = new Cell();
    boolean t = cell.addLifeForm(bob);
    assertTrue(t);
    boolean f = cell.addLifeForm(fred);
    assertFalse(f);
  }

  @Test
  public void testRemoveLifeForm() throws EnvironmentException {
    LifeForm bob = new MockLifeForm("Bob", 40);
    Cell cell = new Cell();
    cell.addLifeForm(bob);
    assertEquals(bob, cell.getLifeForm());
    cell.removeLifeForm();
    assertNull(cell.getLifeForm());
  }
}