package ex3;

/**
 * Represents a witness interview running in a separate thread.
 */
public class WitnessInterview implements Runnable {

  /**
   * Executes the witness interview.
   */
  @Override
  public void run() {
    try {
      Thread.sleep(500);
      System.out.println("Witness says: \"I saw nothing.\"");

      Thread.sleep(500);
      System.out.println("Witness says: \"Okay, I saw everything.\"");
    } catch (InterruptedException e) {
      System.out.println("The interview was interrupted.");
      Thread.currentThread().interrupt();
    }
  }

  /**
   * Starts the witness interview and waits for it to finish.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    WitnessInterview witness = new WitnessInterview();
    Thread witnessThread = new Thread(witness);

    System.out.println("Interview starts...");
    witnessThread.start();

    try {
      witnessThread.join();
    } catch (InterruptedException e) {
      System.out.println("Main thread was interrupted while waiting.");
      Thread.currentThread().interrupt();
    }

    System.out.println("Interview finished. Case closed for tonight.");
  }
}