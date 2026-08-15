package ex6;

/**
 * Represents a generic box that can store content of any type.
 *
 * @param <T> type of content stored in the box
 */
public class PymBox<T> {

  private T content;

  /**
   * Creates a box with the given content.
   *
   * @param content content to store in the box
   */
  public PymBox(T content) {
    this.content = content;
  }

  /**
   * Returns the content stored in the box.
   *
   * @return stored content
   */
  public T getContent() {
    return content;
  }
}