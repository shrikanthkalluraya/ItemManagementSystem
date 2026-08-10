package org.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.example.Customer;
import org.example.Item;
import org.junit.jupiter.api.Test;

public class CustomerTest {

    @Test
    void testAddToWishlist() {
        Customer customer = new Customer();

        Item item = new Item(
                "1",
                "Laptop",
                1000.0,
                5
        );

        customer.addToWishlist(item);

        assertEquals(1, customer.getWishlist().size());
        assertTrue(customer.getWishlist().contains(item));
    }

    @Test
    void testRemoveFromWishlist() {
        Customer customer = new Customer();

        Item item = new Item(
                "1",
                "Laptop",
                1000.0,
                5
        );

        customer.addToWishlist(item);
        customer.removeFromWishlist(item);

        assertTrue(customer.getWishlist().isEmpty());
    }

    @Test
    void testDuplicateItemsNotAdded() {
        Customer customer = new Customer();

        Item item1 = new Item(
                "1",
                "Laptop",
                1000.0,
                5
        );

        Item item2 = new Item(
                "1",
                "Laptop",
                1000.0,
                5
        );

        customer.addToWishlist(item1);
        customer.addToWishlist(item2);

        assertEquals(1, customer.getWishlist().size());
    }

    @Test
    void testMultipleUniqueItems() {
        Customer customer = new Customer();

        Item laptop = new Item(
                "1",
                "Laptop",
                1000.0,
                5
        );

        Item phone = new Item(
                "2",
                "Phone",
                500.0,
                10
        );

        Item book = new Item(
                "3",
                "Book",
                50.0,
                3
        );

        customer.addToWishlist(laptop);
        customer.addToWishlist(phone);
        customer.addToWishlist(book);

        assertEquals(3, customer.getWishlist().size());
    }
}