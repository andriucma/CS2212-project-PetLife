package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class InventoryTest {

    private Inventory inventory;
    private Food basicFood;
    private Gift plushToy;

    @BeforeEach
    void setUp() {
        System.out.println("setUpClass()");
        inventory = new Inventory();
        basicFood = new Food("Basic Food", 0, 20);
        plushToy = new Gift("Plush Toy", 25);
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDownClass()");
        inventory = null;
    }

    @Test
    void testConstructor() {
        Inventory inv = new Inventory();
        assertNotNull(inv.getItems());
        assertFalse(inv.getItems().isEmpty()); // Confirm starter items were added
    }

    @Test
    void addItem() {
        Food testFood = new Food("Super Snack", 0, 5);
        inventory.addItem(testFood, 5);
        assertEquals(5, inventory.getItems().get(testFood));
    }

    @Test
    void useItem() {
        // Use item that exists
        boolean used = inventory.useItem(plushToy);
        assertTrue(used);
        int remaining = inventory.getItems().getOrDefault(plushToy, 0);
        assertEquals(1, remaining); // 2 - 1 = 1

        // Use item that does not exist
        Gift test = new Gift("Fake Item", 50);
        boolean result = inventory.useItem(test);
        assertFalse(result);
    }

    @Test
    void getItems() {
        Map<Item, Integer> items = inventory.getItems();

        assertNotNull(items);
        assertFalse(items.isEmpty()); // Given starter items so shouldn't be empty
        assertTrue(items.containsKey(basicFood));
        assertEquals(5, items.get(basicFood));
    }
}