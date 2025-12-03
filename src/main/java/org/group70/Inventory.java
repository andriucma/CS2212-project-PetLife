package org.group70;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Anthony Stefaunto
 * <p>
 * This class represents the pet's inventory. It utilizes a hash map as a data
 * structure to efficiently store and retrieve the multiple data items (food and
 * gifts) that the pet will use.
 * </p>
 */
public class Inventory {

    private final Map<Item, Integer> items; // Where the integer is the quantity of the item

    /**
     * Constructor. Used when constructing a new pet.
     */
    public Inventory() {
        this.items = new HashMap<>();
        startingItems();
    }

    /**
     * Create a new set of items that the pet will start with.
     */
    private void startingItems() {
        // Add some starter items
        addItem(new Food("Basic Food", 0, 20), 5);
        addItem(new Food("Premium Food", 3, 40), 2);
        addItem(new Food("Treat", 1, 10), 10);

        addItem(new Gift("Ball", 15), 3);
        addItem(new Gift("Plush Toy", 25), 2);
        addItem(new Gift("Bell", 20), 3);
    }

    /**
     * Add an item to the pet's inventory.
     *
     * @param item The item to be added.
     * @param quantity The quantity of the item to be added.
     */
    public void addItem(Item item, int quantity) {
        items.put(item, items.getOrDefault(item, 0) + quantity);
    }

    /**
     * Consumes an item if it is available to the pet.
     *
     * @param item The item to be used.
     * @return true if the item is available to use, false otherwise.
     */
    public boolean useItem(Item item) {
        Integer currentQuantity = items.get(item);
        if (currentQuantity != null && currentQuantity > 0) {
            if (currentQuantity == 1) {
                items.remove(item);
            } else {
                items.put(item, currentQuantity - 1);
            }
            return true;
        }
        return false;
    }

    // Getters and Setters
    public Map<Item, Integer> getItems() {
        return new HashMap<>(items);
    }
}
