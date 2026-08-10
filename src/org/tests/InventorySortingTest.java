package org.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.example.Item;
import org.example.PriceComparator;
import org.example.QuantityComparator;
import org.junit.jupiter.api.Test;

public class InventorySortingTest {

    @Test
    void testSortByPrice() {
        List<Item> items = new ArrayList<>();

        Item item1 = new Item("1", "Laptop", 1000.0, 5);
        Item item2 = new Item("2", "Book", 50.0, 3);
        Item item3 = new Item("3", "Phone", 500.0, 10);

        items.add(item1);
        items.add(item2);
        items.add(item3);

        items.sort(new PriceComparator());

        assertEquals("2", items.get(0).getId());
        assertEquals("3", items.get(1).getId());
        assertEquals("1", items.get(2).getId());
    }

    @Test
    void testSortByQuantity() {
        List<Item> items = new ArrayList<>();

        Item item1 = new Item("1", "Laptop", 1000.0, 5);
        Item item2 = new Item("2", "Book", 50.0, 2);
        Item item3 = new Item("3", "Phone", 500.0, 10);

        items.add(item1);
        items.add(item2);
        items.add(item3);

        items.sort(new QuantityComparator());

        assertEquals("2", items.get(0).getId());
        assertEquals("1", items.get(1).getId());
        assertEquals("3", items.get(2).getId());
    }
}
