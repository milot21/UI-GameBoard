package environment;

public interface EnvironmentObserver {
  void updateCell(int row, int col);
  void updateAll();
}
