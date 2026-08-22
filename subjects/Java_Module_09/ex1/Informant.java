package ex1;

/**
 * Represents an informant that can be executed by a Thread.
 */
public class Informant implements Runnable {

  /**
   * Prints the informant's message.
   */
  @Override
  public void run() {
    System.out.println("The informant whispers a name...");
  }

  /**
   * Creates and starts a Thread using an Informant Runnable.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    // Runnable is more flexible because a class man implement multiple interfaces,
    // while Java allows a class to extend only one class.
    new Thread(new Informant()).start();
  }
}