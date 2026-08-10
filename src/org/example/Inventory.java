package org.example;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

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
}
