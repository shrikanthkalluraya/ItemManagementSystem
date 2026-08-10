package org.example;

import java.util.*;

public class Inventory<T extends Item> {
    private Map<String, T> items = new HashMap<>();

    private LinkedList<Item> recentlyViewedItems = new LinkedList<>();

    public void addItem(T item) {
        items.put(item.getId(), item);
    }

    public T removeItem(String id) {
        return items.remove(id);
    }

    public T getItem(String id) {
        return items.get(id);
    }

    public Collection<T> getAllItems() {
        return items.values();
    }

    public void addRecentlyViewedItem(Item item) {
        recentlyViewedItems.addLast(item);

        if (recentlyViewedItems.size() > 10) {
            recentlyViewedItems.removeFirst();
        }
    }

    public LinkedList<Item> getRecentlyViewedItems() {
        return recentlyViewedItems;
    }

    // Milestone 5

    public List<T> filterByPriceRange(double minPrice, double maxPrice) {
        List<T> result = new ArrayList<>();

        for (T item : items.values()) {
            if (item.getPrice() >= minPrice &&
                    item.getPrice() <= maxPrice) {
                result.add(item);
            }
        }

        return result;
    }

    public List<T> filterByAvailability() {
        List<T> result = new ArrayList<>();

        for (T item : items.values()) {
            if (item.getQuantity() > 0) {
                result.add(item);
            }
        }

        return result;
    }
}
