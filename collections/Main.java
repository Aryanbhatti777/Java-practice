package collections;

import java.util.HashSet;
import java.util.Set;

public class Main {
    
    public static void main(String[] args) {
        
        Restaurant restaurant = new Restaurant();
        restaurant.addToMenu(new MenuItem("Masala dosa", 120));
        restaurant.addToMenu(new MenuItem("Paneer Tikka", 250));

        restaurant.like("rahul");
        restaurant.like("rahul");
        restaurant.like("rahul");
        restaurant.like("Jyoti");

        System.out.println("Likes: " + restaurant.getLikes());
        
        restaurant.placeOrder("Order #1 (Rahul)");
        restaurant.placeOrder("Order #2 (Jyoti)");
        restaurant.placeOrder("Order #3 (Amit)");

        System.out.println("Cooking first: " + restaurant.nextOrderToCook());

        System.out.println("Dosa costs Rs " + restaurant.findItem("Masala dosa").getPrice());

        Set<MenuItem> dishes = new HashSet<>();

        dishes.add(new MenuItem("Masala Dosa", 120));
        dishes.add(new MenuItem("Masala Dosa", 120));
        System.out.println("Unique dishes: " + dishes.size());
    }
}
