package ex4;

import java.util.List;

/**
 * Calculates the total mass of numeric lists.
 */
public class PymStorage {

  /**
   * Calculates the total mass of all numbers in the list.
   *
   * <p>List<? extends Number> allows us to read every element as a
   * Number because every possible element is a subtype of Number.
   * However, we cannot add elements because the exact subtype is unknown.
   *
   * @param items the list of numbers
   * @return the total mass as a double
   */
  double totalMass(List<? extends Number> items) {
    double total = 0;

    for (Number n : items) {
      total += n.doubleValue();
    }

    return total;
  }

  /**
   * Runs examples using Integer and Double lists.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    List<Integer> i = List.of(5, 4, 6);
    List<Double> d = List.of(2.5, 3.0, 2.0);
    PymStorage p = new PymStorage();

    System.out.println("Total mass (integers): " + p.totalMass(i));
    System.out.println("Total mass (doubles): " + p.totalMass(d));
  }
}
