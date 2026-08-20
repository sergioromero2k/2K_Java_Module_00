package ex5;

/**
 * Represents an armored vault that safely counts gold bars using threads.
 */
public class ArmoredVault {

  /** Number of gold bars in the vault. */
  public static int goldBars = 0;

  /**
   * Adds one gold bar in a thread-safe manner.
   */
  public static synchronized void addGoldBar() {
    goldBars++;
  }

  /**
   * Runs three tests using 100 threads.
   *
   * @param args command-line arguments
   * @throws InterruptedException if a thread is interrupted while waiting
   */
  public static void main(String[] args) throws InterruptedException {

    for (int run = 1; run <= 3; run++) {
      goldBars = 0;

      Thread[] threads = new Thread[100];

      for (int i = 0; i < 100; i++) {
        threads[i] = new Thread(new Runnable() {
          @Override
          public void run() {
            addGoldBar();
          }
        });

        threads[i].start();
      }

      for (int i = 0; i < 100; i++) {
        threads[i].join();
      }

      System.out.println("Run " + run + ": goldBars = " + goldBars);
    }
  }
}