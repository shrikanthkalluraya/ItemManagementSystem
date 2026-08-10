package org.example;

import java.util.HashSet;
import java.util.Set;

public class Customer {

    private Set<Item> wishlist = new HashSet<>();

    public void addToWishlist(Item item) {
        wishlist.add(item);
    }

    public void removeFromWishlist(Item item) {
        wishlist.remove(item);
    }

    public Set<Item> getWishlist() {
        return wishlist;
    }
}