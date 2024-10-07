package gameplay;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TestSimpleTimer {

  @Test
  public void testTimerInitialization() {
    Timer t = new SimpleTimer();
    assertTrue(t instanceof Timer);
  }

  @Test
  public void testSimpleTimer() {
    SimpleTimer t = new SimpleTimer();
    t.timeChanged();
    t.timeChanged();
    assertEquals(2, t.getRound());
    t.timeChanged();
    assertEquals(3, t.getRound());
  }
  @Test
  public void testAddTimeObserver() {
    SimpleTimer t = new SimpleTimer();
    MockSimpleTimerObserver o = new MockSimpleTimerObserver();
    t.addTimeObserver(o);
    assertEquals(1, t.getNumObservers());
  }

  @Test
  public void testRemoveTimeObserver() {
    SimpleTimer t = new SimpleTimer();
    MockSimpleTimerObserver o = new MockSimpleTimerObserver();
    t.addTimeObserver(o);
    assertEquals(1, t.getNumObservers());
    t.removeTimeObserver(o);
    assertEquals(0, t.getNumObservers());
  }

  @Test
  public void testTimeChangedWO() {
    SimpleTimer t = new SimpleTimer();
    MockSimpleTimerObserver o = new MockSimpleTimerObserver();
    t.addTimeObserver(o);
    t.timeChanged();
    assertEquals(1, t.getRound());
    assertEquals(1, o.myTime);
    MockSimpleTimerObserver o2 = new MockSimpleTimerObserver();
    t.addTimeObserver(o2);
    t.timeChanged();
    assertEquals(2, t.getRound());
    assertEquals(2, o2.myTime);
  }

  @Test
  public void testTimeChangedNO() {
    SimpleTimer t = new SimpleTimer();
    t.timeChanged();
    t.timeChanged();
    assertEquals(2, t.getRound());
  }

  @Test
  public void testSimpleTimerAsThread() throws InterruptedException {
    SimpleTimer st = new SimpleTimer(1000);
    st.start();
    Thread.sleep(250);
    for (int x = 0; x < 5; x++) {
      assertEquals(x, st.getRound());
      Thread.sleep(1000);
    }
  }
}
