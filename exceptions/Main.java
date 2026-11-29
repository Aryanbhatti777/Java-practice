package exceptions;

public class Main {

    public static void main(String[] args) {

        Menu menu = new Menu();
        menu.add(new MenuItem("A", 120));
        menu.add(new MenuItem("B", 250));

        try {
            MenuItem item = menu.findItem("Pizza");
            System.out.println("Added to cart");
            System.out.println("Price: Rs " + item.getPrice());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Search finished");
        }
    }
}
