package oops_practice.inheritance;

public class Main {
    public static void main(String[] args) {
        
        UpiPayment upi = new UpiPayment(410, "rahul@okaxis");
        CardPayment card = new CardPayment(250, "239023u0432");

        System.out.println(upi.getReceipt());
        System.out.println(card.getReceipt());
    }
}