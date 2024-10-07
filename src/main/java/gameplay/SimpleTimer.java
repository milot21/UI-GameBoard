package gameplay;

import java.util.ArrayList;
import java.util.List;

public class SimpleTimer extends java.lang.Thread implements Timer {
  private List<TimerObserver> theObservers = new ArrayList<TimerObserver>();
  private int round;
  private int sleepTime;

  public SimpleTimer() {

  }

  public SimpleTimer(int sleep) {
    sleepTime = sleep;
  }

  @Override
  public void addTimeObserver(TimerObserver o) {
    theObservers.add(o);
  }

  @Override
  public void timeChanged() {
    round++;
    theObservers.forEach(o -> o.updateTime(round));
  }

  @Override
  public void removeTimeObserver(TimerObserver o) {
    theObservers.remove(o);
  }

  public int getNumObservers() {
    int size = theObservers.size();
    return size;
  }

  public int getRound() {
    return round;
  }

  /**
   * Updates round at a fixed interval
   */
  public void run() {
    for (int i = 0; i < 50; i++) {
      try {
        Thread.sleep(sleepTime);
      } catch (InterruptedException e) {
        System.out.println("bad");
      }
      timeChanged();
    }
  }
}
