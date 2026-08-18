package ex4;

/**
 * Simulates a bank heist using multiple threads to collect gold bars.
 */
public class BankHeist {
  private static int goldBars = 0;

  /**
   * Runs the bank heist simulation three times.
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
          /**
           * Adds one gold bar to the total.
           */
          @Override
          public void run() {
            goldBars++;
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