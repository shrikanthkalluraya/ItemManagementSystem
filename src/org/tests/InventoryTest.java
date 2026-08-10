package org.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.example.*;
import org.junit.jupiter.api.Test;

import java.util.Collection;


public class InventoryTest {

    @Test
    void testAddAndRetrieveItem() {
        Inventory<Item> inventory = new Inventory<>();

        Item item = new Item("1", "Apple", 10.0, 5);

        inventory.addItem(item);

        assertEquals(item, inventory.getItem("1"));
    }

    @Test
    void testRemoveItem() {
        Inventory<Item> inventory = new Inventory<>();

        Item item = new Item("1", "Apple", 10.0, 5);

        inventory.addItem(item);

        Item removedItem = inventory.removeItem("1");

        assertEquals(item, removedItem);
        assertNull(inventory.getItem("1"));
    }

    @Test
    void testGetAllItems() {
        Inventory<Item> inventory = new Inventory<>();

        Item item1 = new Item("1", "Apple", 10.0, 5);
        Item item2 = new Item("2", "Orange", 20.0, 3);

        inventory.addItem(item1);
        inventory.addItem(item2);

        Collection<Item> items = inventory.getAllItems();

        assertEquals(2, items.size());
        assertTrue(items.contains(item1));
        assertTrue(items.contains(item2));
    }

    @Test
    void testDuplicateId() {
        Inventory<Item> inventory = new Inventory<>();

        Item item1 = new Item("1", "Apple", 10.0, 5);
        Item item2 = new Item("1", "Orange", 20.0, 3);

        inventory.addItem(item1);
        inventory.addItem(item2);

        // HashMap replaces the old item when the ID is duplicated
        assertEquals(item2, inventory.getItem("1"));

        assertEquals(1, inventory.getAllItems().size());
    }

    @Test
    void testGetNonExistingItem() {
        Inventory<Item> inventory = new Inventory<>();

        assertNull(inventory.getItem("999"));
    }

    @Test
    void testRemoveNonExistingItem() {
        Inventory<Item> inventory = new Inventory<>();

        assertNull(inventory.removeItem("999"));
    }


    @Test
    void testElectronics() {
        Electronics item =
                new Electronics("E1", "Laptop", 1000.0, 5, 2);

        assertEquals("E1", item.getId());
        assertEquals("Laptop", item.getName());
        assertEquals(1000.0, item.getPrice());
        assertEquals(5, item.getQuantity());
        assertEquals(2, item.getWarranty());
    }

    @Test
    void testClothing() {
        Clothing item =
                new Clothing("C1", "T-Shirt", 25.0, 10, "L");

        assertEquals("C1", item.getId());
        assertEquals("T-Shirt", item.getName());
        assertEquals(25.0, item.getPrice());
        assertEquals(10, item.getQuantity());
        assertEquals("L", item.getSize());
    }

    @Test
    void testBook() {
        Book item =
                new Book("B1", "Clean Code", 40.0, 3, "Robert Martin");

        assertEquals("B1", item.getId());
        assertEquals("Clean Code", item.getName());
        assertEquals(40.0, item.getPrice());
        assertEquals(3, item.getQuantity());
        assertEquals("Robert Martin", item.getAuthor());
    }

    @Test
    void testElectronicsInInventory() {
        Inventory<Electronics> inventory = new Inventory<>();

        Electronics laptop =
                new Electronics("E1", "Laptop", 1000.0, 5, 2);

        inventory.addItem(laptop);

        assertEquals(laptop, inventory.getItem("E1"));
        assertEquals(2, inventory.getItem("E1").getWarranty());
    }

    @Test
    void testClothingInInventory() {
        Inventory<Clothing> inventory = new Inventory<>();

        Clothing shirt =
                new Clothing("C1", "T-Shirt", 25.0, 10, "L");

        inventory.addItem(shirt);

        assertEquals(shirt, inventory.getItem("C1"));
        assertEquals("L", inventory.getItem("C1").getSize());
    }

    @Test
    void testBookInInventory() {
        Inventory<Book> inventory = new Inventory<>();

        Book book =
                new Book("B1", "Clean Code", 40.0, 3, "Robert Martin");

        inventory.addItem(book);

        assertEquals(book, inventory.getItem("B1"));
        assertEquals("Robert Martin", inventory.getItem("B1").getAuthor());
    }
}