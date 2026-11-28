package oops_practice.encapsulation;

public class MenuItem {
    
    private final String name;
    private final double price;

    MenuItem(String name, double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.name = name;
        this.price = price;
    }

    String getName() {
        return name;
    }

    double getPrice() {
        return price;
    }

}
