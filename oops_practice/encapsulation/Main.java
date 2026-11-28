package oops_practice.encapsulation;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        order.addItem(new MenuItem("Masala Dosa", 120));
        order.addItem(new MenuItem("Paneer Tikka", 250));

        for (int i = 0; i < 25; i++) {
            order.getItems().add(new MenuItem("Dosa", 133));
        }

        System.out.println("Items: " + order.getItems().size());
        System.out.println("Total: Rs " + order.getTotalAmount());
    }
}