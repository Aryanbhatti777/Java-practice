package generics;

public class Customer {
    
    private final String name;
    private final String number;

    Customer(String name, String number) {
        this.name = name;
        this.number = number;
    }

    String getName() {
        return this.name;
    }
}
