package generics;

// import java.util.ArrayList;
// import java.util.List;

public class Main {
    
    // @SuppressWarnings({"rawtypes", "unchecked"})

    public static void main(String[] args) {

        // <> are generic types which are provided to prevent runtime errors
        // List<MenuItem> items = new ArrayList<>();
        // items.add(new MenuItem("Masala dosa", 120));
        // // items.add("Paneer Tikka");

        // for (Object o : items) {
        //     MenuItem item = (MenuItem) o;
        //     System.out.println(item.getName());
        // }

        Repository<MenuItem> menu = new Repository<>();
        menu.save("D1", new MenuItem("Masala Dosa", 120));
        menu.save("P1", new MenuItem("Paneer Tikka", 250));

        Repository<Customer> customers = new Repository<>();
        customers.save("8199866932", new Customer("Rahul", "9817364463"));

        MenuItem dosa = menu.findById("D1");
        System.out.println(dosa.getName() + " costs Rs " + dosa.getPrice());
        System.out.println("Customer: " + customers.findById("8199866932").getName());
        System.out.println("Dishes stored: "+ menu.count());
        
    }
}
