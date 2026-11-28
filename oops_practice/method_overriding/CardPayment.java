package oops_practice.method_overriding;

public class CardPayment extends Payment {
    private final String cardNumber;
    
    CardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    @Override 
    void pay() {
        String lastFour = cardNumber.substring(cardNumber.length() - 4);
        System.out.println("Paid Rs " + amount + " using card ending " + lastFour);
    }
}
