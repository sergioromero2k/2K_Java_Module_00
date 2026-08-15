package ex6;

import java.util.List;

/**
 * Represents an inventory containing generic PymBox objects.
 */
public class MultiverseInventory {

  /**
   * Counts the number of boxes in the inventory.
   *
   * <p>The wildcard allows the method to receive PymBox objects
   * containing any type of content.
   *
   * @param inventory list of PymBox objects
   * @return number of boxes in the inventory
   */
  int countBoxes(List<? extends PymBox<?>> inventory) {
    return inventory.size();
  }

  /**
   * Creates a Marvel inventory and displays the number of boxes.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    List<PymBox<String>> inventory = List.of(
        new PymBox<>("Ant-Man suit"),
        new PymBox<>("Wasp suit"),
        new PymBox<>("Pym Particle")
    );

    MultiverseInventory multiverseInventory = new MultiverseInventory();

    System.out.println(
        "Number of boxes: " + multiverseInventory.countBoxes(inventory));
  }
}