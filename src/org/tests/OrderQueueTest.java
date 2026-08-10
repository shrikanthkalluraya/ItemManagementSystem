package org.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.example.Order;
import org.example.OrderQueue;
import org.junit.jupiter.api.Test;

public class OrderQueueTest {

    @Test
    void testExpressOrderProcessedFirst() {
        OrderQueue queue = new OrderQueue();

        Order regular = new Order("R1", false);
        Order express = new Order("E1", true);

        queue.addOrder(regular);
        queue.addOrder(express);

        Order processed = queue.processOrder();

        assertEquals("E1", processed.getOrderId());
        assertTrue(processed.isExpress());
    }

    @Test
    void testMultipleOrders() {
        OrderQueue queue = new OrderQueue();

        Order regular1 = new Order("R1", false);
        Order express1 = new Order("E1", true);
        Order regular2 = new Order("R2", false);
        Order express2 = new Order("E2", true);

        queue.addOrder(regular1);
        queue.addOrder(express1);
        queue.addOrder(regular2);
        queue.addOrder(express2);

        // Express orders should come first
        assertTrue(queue.processOrder().isExpress());
        assertTrue(queue.processOrder().isExpress());

        // Regular orders should come after
        assertFalse(queue.processOrder().isExpress());
        assertFalse(queue.processOrder().isExpress());
    }

    @Test
    void testAllExpressOrders() {
        OrderQueue queue = new OrderQueue();

        queue.addOrder(new Order("E1", true));
        queue.addOrder(new Order("E2", true));
        queue.addOrder(new Order("E3", true));

        assertTrue(queue.processOrder().isExpress());
        assertTrue(queue.processOrder().isExpress());
        assertTrue(queue.processOrder().isExpress());
    }

    @Test
    void testAllRegularOrders() {
        OrderQueue queue = new OrderQueue();

        queue.addOrder(new Order("R1", false));
        queue.addOrder(new Order("R2", false));

        assertFalse(queue.processOrder().isExpress());
        assertFalse(queue.processOrder().isExpress());
    }

    @Test
    void testEmptyQueue() {
        OrderQueue queue = new OrderQueue();

        assertNull(queue.processOrder());
    }
}
