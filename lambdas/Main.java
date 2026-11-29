package lambdas;

import java.util.ArrayList;

import java.util.List;


public class Main {
    
    public static void main(String[] args) {
        
        List<MenuItem> menu = new ArrayList<>();

        menu.add(new MenuItem("Paneer Tikka", 250));
        menu.add(new MenuItem("Masala Dosa",120));
        menu.add(new MenuItem("Chicken Biryani", 320));
        menu.add(new MenuItem("Filter Coffee", 60));

        menu.sort(new PriceComparator());

        // we can also write comparator class as this. this is called anonymus class. we don't need to make saperate class if we use this.

        // comparator is a functional interface.

        // menu.sort(new Comparator<MenuItem>() {
            
        //     @Override 
        //     public int compare(MenuItem a, MenuItem b) {
        //         return Double.compare(a.getPrice(), b.getPrice());
        //     }
        // });

        // to avoid upper complex and large lambdas or lambda functions are introduced; this makes it easier

        menu.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));

        menu.forEach(item -> System.out.println(item.getName()));
        System.out.println(menu);
    }
}
