package oops_practice.polymorphism;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        Payment p = new UpiPayment(100, "Aryan00");
        Payment s = new CardPayment(199, "123456");
        

        List<Payment> payments = List.of(p, s);

        for (Payment payment : payments) {
            payment.pay();
            System.out.println(payment.getReceipt());
        }

    }
}
