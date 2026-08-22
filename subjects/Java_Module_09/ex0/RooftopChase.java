package ex0;

/**
 * Represents Spider-Noir chasing a suspect on the rooftop.
 */
public class RooftopChase extends Thread {

  /**
   * Prints the chasing message five times.
   */
  @Override
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println("Spider-Noir is chasing the suspect...");
    }
  }

  /**
   * Creates and starts a RooftopChase thread.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    RooftopChase r = new RooftopChase();

    // start() creates a new thread and then calls run() on that thread.
    // Calling run() directly does not create a new thread; it executes
    // the method in the current thread.
    r.start();
  }
}