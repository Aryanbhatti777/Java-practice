package oops_practice.abstraction;

public class Main {
    
    public static void main(String[] args) {
        
        UpiPayment upi = new UpiPayment(123, "hello@axis.com");

        upi.pay();
        upi.refund();

        // Cannot inititate Payment type object because it is an abstract class

        // Payment p = new Payment(123);
        
    }
}
