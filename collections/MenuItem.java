package collections;

import java.util.Objects;

public class MenuItem {
    
    private final String name;
    private final double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    String getName() {
        return name;
    }

    double getPrice() {
        return price;
    }

    @Override 
    public boolean equals(Object other) {
        if (!(other instanceof MenuItem)) {
            return false;
        }

        MenuItem item = (MenuItem) other;
        return name.equals(item.name) && Double.compare(price, item.price) == 0;

    }

    @Override 
    public int hashCode() {
        return Objects.hash(name, price);
    }
}
