package oops_practice.polymorphism;

public class CardPayment extends Payment {
    private final String cardNumber;

    CardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    void pay() {
        System.out.println("payment done by card of " + amount + " by card number " + cardNumber);
    }
}
