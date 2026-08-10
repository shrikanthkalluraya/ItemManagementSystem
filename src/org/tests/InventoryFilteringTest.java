package org.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.example.Inventory;
import org.example.Item;
import org.junit.jupiter.api.Test;

public class InventoryFilteringTest {

    @Test
    void testFilterByPriceRange() {
        Inventory<Item> inventory = new Inventory<>();

        Item item1 = new Item("1", "Apple", 10.0, 5);
        Item item2 = new Item("2", "Laptop", 1000.0, 2);
        Item item3 = new Item("3", "Book", 50.0, 3);

        inventory.addItem(item1);
        inventory.addItem(item2);
        inventory.addItem(item3);

        List<Item> result =
                inventory.filterByPriceRange(20.0, 100.0);

        assertEquals(1, result.size());
        assertEquals("3", result.get(0).getId());
    }

    @Test
    void testFilterByAvailability() {
        Inventory<Item> inventory = new Inventory<>();

        Item available = new Item("1", "Apple", 10.0, 5);
        Item unavailable = new Item("2", "Laptop", 1000.0, 0);

        inventory.addItem(available);
        inventory.addItem(unavailable);

        List<Item> result = inventory.filterByAvailability();

        assertEquals(1, result.size());
        assertEquals("1", result.get(0).getId());
    }

    @Test
    void testFilterByPriceRangeIncludesBoundary() {
        Inventory<Item> inventory = new Inventory<>();

        Item item1 = new Item("1", "Apple", 10.0, 5);
        Item item2 = new Item("2", "Book", 20.0, 5);

        inventory.addItem(item1);
        inventory.addItem(item2);

        List<Item> result =
                inventory.filterByPriceRange(10.0, 20.0);

        assertEquals(2, result.size());
    }

    @Test
    void testFilterWhenNoItemsMatch() {
        Inventory<Item> inventory = new Inventory<>();

        Item item = new Item("1", "Apple", 10.0, 5);

        inventory.addItem(item);

        List<Item> result =
                inventory.filterByPriceRange(100.0, 200.0);

        assertTrue(result.isEmpty());
    }
}