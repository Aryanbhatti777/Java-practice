package oops_practice.method_overriding;

public class Main {
    
    public static void main(String[] args) {
        
        UpiPayment upi = new UpiPayment(1230, "aryan@bob.com");

        upi.pay();

        System.out.println(upi.getRecipet());
    }
    
}
