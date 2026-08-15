package ex3;

/**
 * Compares two objects and returns the biggest one.
 */
public class SizeComparator {

  /**
   * Returns the biggest of two comparable objects.
   *
   * @param <T> the type of the objects
   * @param a the first object
   * @param b the second object
   * @return the biggest object
   */
  public static <T extends Comparable<T>> T biggest(T a, T b) {
    return a.compareTo(b) > 0 ? a : b;
  }

  /**
   * Runs examples of the biggest method.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    System.out.println("Biggest size: " + biggest(4500, 3200));
    System.out.println("Biggest name: " + biggest("Scott", "Hope"));
  }
}

