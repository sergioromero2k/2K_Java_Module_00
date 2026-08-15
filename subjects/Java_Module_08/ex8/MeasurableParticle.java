package ex8;

/**
 * Represents a measurable particle with a specific size.
 * Implements Comparable to allow comparison between particles based on size.
 */
public class MeasurableParticle implements Comparable<MeasurableParticle> {

  private double size;

  /**
   * Constructs a MeasurableParticle with the specified size.
   *
   * @param size the size of the particle
   */
  public MeasurableParticle(double size) {
    this.size = size;
  }

  /**
   * Compares this particle with another particle based on their sizes.
   *
   * @param other the other particle to compare against
   * @return a negative integer, zero, or a positive integer as this particle
   *         is less than, equal to, or greater than the specified particle
   */
  @Override
  public int compareTo(MeasurableParticle other) {
    return Double.compare(this.size, other.size);
  }

  /**
   * Returns a string representation of the particle's size.
   *
   * @return string representation of the size
   */
  @Override
  public String toString() {
    return String.valueOf(size);
  }
}