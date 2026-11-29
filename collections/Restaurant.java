package collections;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Restaurant {
    
    // Map dont traverse all to find.
    private final Map<String, MenuItem> menu = new HashMap<>();
    // Hashset is used for uniqueness.
    private final Set<String> likedBy = new HashSet<>();
    private final Queue<String> pendingOrders = new ArrayDeque<>();

    void addToMenu(MenuItem item) {
        menu.put(item.getName(), item);
    }

    MenuItem findItem(String name) {
        
        return menu.get(name);
    }

    void like(String user) {
        likedBy.add(user);
    }

    int getLikes() {
        return likedBy.size();
    }

    void placeOrder(String order) {
        pendingOrders.add(order);
    }

    String nextOrderToCook() {
        return pendingOrders.poll();
    }
}
