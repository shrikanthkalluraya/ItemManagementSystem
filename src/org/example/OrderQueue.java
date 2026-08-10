package org.example;

import java.util.PriorityQueue;

public class OrderQueue {

    private PriorityQueue<Order> orders;

    public OrderQueue() {
        orders = new PriorityQueue<>(
                (order1, order2) -> {
                    if (order1.isExpress() && !order2.isExpress()) {
                        return -1;
                    }

                    if (!order1.isExpress() && order2.isExpress()) {
                        return 1;
                    }

                    return 0;
                }
        );
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public Order processOrder() {
        return orders.poll();
    }
}
