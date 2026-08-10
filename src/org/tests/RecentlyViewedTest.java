package org.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.LinkedList;

import org.example.Inventory;
import org.example.Item;
import org.junit.jupiter.api.Test;

public class RecentlyViewedTest {

    @Test
    void testAddRecentlyViewedItem() {
        Inventory<Item> inventory = new Inventory<>();

        Item item = new Item("1", "Apple", 10.0, 5);

        inventory.addRecentlyViewedItem(item);

        LinkedList<Item> recentlyViewed =
                inventory.getRecentlyViewedItems();

        assertEquals(1, recentlyViewed.size());
        assertEquals(item, recentlyViewed.getFirst());
    }

    @Test
    void testRecentlyViewedMaximumSize() {
        Inventory<Item> inventory = new Inventory<>();

        // Add 11 items
        for (int i = 1; i <= 11; i++) {
            Item item = new Item(
                    String.valueOf(i),
                    "Item" + i,
                    i * 10.0,
                    i
            );

            inventory.addRecentlyViewedItem(item);
        }

        LinkedList<Item> recentlyViewed =
                inventory.getRecentlyViewedItems();

        // Size should never exceed 10
        assertEquals(10, recentlyViewed.size());
    }

    @Test
    void testOldestItemIsRemoved() {
        Inventory<Item> inventory = new Inventory<>();

        // Add 11 items
        for (int i = 1; i <= 11; i++) {
            Item item = new Item(
                    String.valueOf(i),
                    "Item" + i,
                    i * 10.0,
                    i
            );

            inventory.addRecentlyViewedItem(item);
        }

        LinkedList<Item> recentlyViewed =
                inventory.getRecentlyViewedItems();

        // Item 1 should have been removed
        assertEquals("2", recentlyViewed.getFirst().getId());

        // Item 11 should be the newest
        assertEquals("11", recentlyViewed.getLast().getId());
    }

    @Test
    void testRecentlyViewedOrder() {
        Inventory<Item> inventory = new Inventory<>();

        Item item1 = new Item("1", "Item1", 10.0, 1);
        Item item2 = new Item("2", "Item2", 20.0, 2);
        Item item3 = new Item("3", "Item3", 30.0, 3);

        inventory.addRecentlyViewedItem(item1);
        inventory.addRecentlyViewedItem(item2);
        inventory.addRecentlyViewedItem(item3);

        LinkedList<Item> recentlyViewed =
                inventory.getRecentlyViewedItems();

        assertEquals("1", recentlyViewed.get(0).getId());
        assertEquals("2", recentlyViewed.get(1).getId());
        assertEquals("3", recentlyViewed.get(2).getId());
    }
}