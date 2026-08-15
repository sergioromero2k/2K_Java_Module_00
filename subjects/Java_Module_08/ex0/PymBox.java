package ex0;

/**
 * A generic box that stores a single element of any type.
 *
 * @param <T> the type of the content stored in the box
 */
public class PymBox<T> {

  private T content;

  /**
   * Creates a box containing the specified content.
   *
   * @param content the initial content of the box
   */
  public PymBox(T content) {
    this.content = content;
  }

  /**
   * Opens the box and returns its content.
   *
   * @return the content stored in the box
   */
  public T open() {
    return content;
  }

  /**
   * Tests the box with String and Integer values.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    PymBox<String> textContainer = new PymBox<>("Ant-Man suit");
    PymBox<Integer> intContainer = new PymBox<>(2023);

    System.out.println("Box contains: " + textContainer.open());
    System.out.println("Box contains: " + intContainer.open());
  }
}