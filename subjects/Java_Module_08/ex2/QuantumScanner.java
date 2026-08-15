package ex2;

/**
 * Scans and prints elements of any type using generic methods.
 */
public class QuantumScanner {

  /**
   * Prints an element of any type.
   *
   * @param <T> the type of the item
   * @param item the item to scan
   */
  public static <T> void printAny(T item) {
    System.out.println("Scanning: " + item);
  }

  /**
   * Prints all elements of a generic array.
   *
   * @param <T> the type of the array elements
   * @param items the array to scan
   */
  public static <T> void printArray(T[] items) {
    for (T item : items) {
      System.out.println("Scanning: " + item);
    }
  }

  /**
   * Tests the generic scanning methods.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    String[] particles = {
        "Pym Particle", "Quantum Realm", "Wasp Suit"
    };
    Integer[] values = {42, 2023, 7};
    printArray(particles);
    printArray(values);
    printAny("Pym Particle");
    printAny(42);
  }
}