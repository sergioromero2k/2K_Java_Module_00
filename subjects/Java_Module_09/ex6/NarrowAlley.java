package ex6;

/**
 * Demonstrates the use of a synchronized block to protect shared data.
 */
public class NarrowAlley {
  private static int goldBars = 0;

  private static final Object lock = new Object();

  /**
   * Collects one gold bar while protecting the shared counter.
   * A synchronized block is preferable to synchronizing the entire method
   * because only the critical operation needs protection. Other operations
   * that do not access shared data can run without holding the lock.
   */
  public static void collectGoldBar() {
    synchronized (lock) {
      goldBars++;
    }
  }

  /**
   * Returns the current number of gold bars.
   *
   * @return the number of gold bars
   */
  public int getGoldBars() {
    return goldBars;
  }

  /**
   * Creates 100 threads and waits for all of them to finish.
   *
   * @param args command-line arguments
   * @throws InterruptedException if a thread is interrupted while waiting
   */
  public static void main(String[] args) throws InterruptedException {
    goldBars = 0;

    Thread[] threads = new Thread[100];

    for (int i = 0; i < 100; i++) {
      threads[i] = new Thread(
          new Runnable() {
            @Override
            public void run() {
              collectGoldBar();
            }
          }
      );

      threads[i].start();
    }

    for (int i = 0; i < 100; i++) {
      threads[i].join();
    }

    NarrowAlley a = new NarrowAlley();
    System.out.println("Run: Gold bars = " + a.getGoldBars());
  }
}