package exceptions;

import java.util.HashMap;
import java.util.Map;



public class Menu {
    
    private final Map<String, MenuItem> items = new HashMap<>();

    void add(MenuItem item) {
        items.put(item.getName(), item);
    }

    MenuItem findItem(String name) throws ItemNotFoundException {

        if (!items.containsKey(name)) {
            throw new ItemNotFoundException(name);
        }
        return items.get(name);
    }
}
