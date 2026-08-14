package ex5;

import java.util.ArrayList;
import java.util.List;

/**
 * Collects Integer samples into lists that can accept Integer
 * or any of its supertypes.
 */
public class SampleCollector {

  /**
   * Adds an Integer value to the destination list.
   *
   * <p>PECS means Producer Extends, Consumer Super.
   * A List<? super Integer> is a consumer of Integer values,
   * so it is safe to add an Integer to it.
   *
   * <p>In contrast, a List<? extends Number> is a producer.
   * We can read Number values from it, but we cannot safely add
   * a Number because the exact subtype accepted by the list is unknown.
   *
   * @param destination list that can accept Integer values
   * @param value Integer value to add to the list
   */
  public void collectSample(List<? super Integer> destination, int value) {
    destination.add(value);
  }

  /**
   * Tests collectSample with Integer, Number, and Object lists.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    List<Integer> integers = new ArrayList<>();
    List<Number> numbers = new ArrayList<>();
    List<Object> objects = new ArrayList<>();

    SampleCollector collector = new SampleCollector();

    collector.collectSample(integers, 10);
    collector.collectSample(numbers, 4555);
    collector.collectSample(objects, -5);

    System.out.println("Sample added to Integer list: " + integers);
    System.out.println("Sample added to Number list: " + numbers);
    System.out.println("Sample added to Object list: " + objects);
  }
}