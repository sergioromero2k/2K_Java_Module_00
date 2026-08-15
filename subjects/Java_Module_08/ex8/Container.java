package ex8;

/**
 * Generic container interface for storing and retrieving items.
 *
 * @param <T> the type of element held in this container
 */
public interface Container<T> {

  /**
   * Stores an item in the container.
   *
   * @param item the item to store
   */
  void store(T item);

  /**
   * Retrieves the stored item from the container.
   *
   * @return the stored item
   */
  T retrieve();
}