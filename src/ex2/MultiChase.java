package ex2;

/**
 * Represents a chase task for a specific suspect.
 */
public class MultiChase implements Runnable {

  private String suspect;

  /**
   * Creates a chase task for a suspect.
   *
   * @param suspect the suspect being chased
   */
  public MultiChase(String suspect) {
    this.suspect = suspect;
  }

  /**
   * Prints the message identifying the suspect being chased.
   */
  @Override
  public void run() {
    for (int i = 0; i < 2; i++) {
      System.out.println("Chasing suspect " + suspect.toUpperCase() + "...");
    }
  }

  /**
   * Creates and starts multiple independent chase threads.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    // Thread execution order is not guaranteed, and this variability is a natural
    // characteristic of concurrency.
    new Thread(new MultiChase("A")).start();
    new Thread(new MultiChase("B")).start();
    new Thread(new MultiChase("C")).start();
  }
}