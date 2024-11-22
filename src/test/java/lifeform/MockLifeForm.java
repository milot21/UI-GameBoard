package lifeform;


import exceptions.EnvironmentException;
import org.junit.Test;

public class MockLifeForm extends LifeForm {
  public MockLifeForm(String name, int points) throws EnvironmentException {
      super(name, points);


  }

  public MockLifeForm(String name, int points, int attack) throws EnvironmentException {
    super(name, points, attack);
  }
}
