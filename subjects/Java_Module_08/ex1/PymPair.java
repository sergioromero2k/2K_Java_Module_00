package ex1;

/**
 * Represents a generic pair of two related values.
 *
 * @param <K> the type of the key
 * @param <V> the type of the value
 */
public class PymPair<K, V> {

  private K key;
  private V value;

  /**
   * Creates a pair with the specified key and value.
   *
   * @param key the first value
   * @param value the second value
   */
  public PymPair(K key, V value) {
    this.key = key;
    this.value = value;
  }

  /**
   * Returns the key of the pair.
   *
   * @return the key
   */
  public K getKey() {
    return key;
  }

  /**
   * Returns the value of the pair.
   *
   * @return the value
   */
  public V getValue() {
    return value;
  }

  /**
   * Tests the pair with different types.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    PymPair<String, String> p1 =
        new PymPair<>("Scott Lang", "Giant");
    PymPair<String, Double> p2 =
        new PymPair<>("Hope van Dyne", 0.02);

    System.out.println(p1.getKey() + " is currently: "
        + p1.getValue());
    System.out.println(p2.getKey() + "'s height: "
        + p2.getValue() + " meters");
  }
}