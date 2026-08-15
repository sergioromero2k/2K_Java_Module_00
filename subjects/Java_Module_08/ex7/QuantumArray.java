package ex7;

/**
 * Generic array that stores and retrieves elements.
 *
 * @param <T> the type of elements stored in the array
 */
public class QuantumArray<T> {

  // Direct creation of a generic array is not allowed in Java.
  // Due to type erasure, T is not available as a concrete type at runtime.
  // Therefore, Java cannot determine which specific array type to create.
  // private T[] items = new T[10];

  @SuppressWarnings("unchecked")
  private T[] items = (T[]) new Object[10];

  /**
   * Stores an element at the specified index.
   *
   * @param index the position where the element is stored
   * @param value the element to store
   */
  void set(int index, T value) {
    items[index] = value;
  }

  /**
   * Retrieves an element from the specified index.
   *
   * @param index the position of the element
   * @return the stored element
   */
  T get(int index) {
    return items[index];
  }
}