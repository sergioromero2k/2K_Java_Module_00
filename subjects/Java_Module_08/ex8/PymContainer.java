package ex8;

/**
 * Generic container for Pym particles with multiple bounds.
 *
 * @param <T> the type of measurable and comparable particle
 */
public class PymContainer<T extends MeasurableParticle
    & Comparable<MeasurableParticle>> implements Container<T> {

  private T particle;

  @Override
  public void store(T item) {
    this.particle = item;
  }

  @Override
  public T retrieve() {
    return this.particle;
  }

  /**
   * Compares the stored particle with another reference particle.
   *
   * @param other the reference particle to compare against
   * @return true if the stored particle is bigger, false otherwise
   */
  public boolean isBiggerThan(T other) {
    return particle.compareTo(other) > 0;
  }

  /**
   * Main method to test the functionality of the container.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    PymContainer<MeasurableParticle> container = new PymContainer<>();
    MeasurableParticle particle = new MeasurableParticle(0.0001);
    MeasurableParticle reference = new MeasurableParticle(0.00001);

    container.store(particle);

    System.out.println("Stored particle with size: " + container.retrieve());
    System.out.println("Is bigger than reference particle: " + container.isBiggerThan(reference));
  }
}