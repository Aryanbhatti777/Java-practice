package oops_practice.polymorphism;

public class UpiPayment extends Payment{
    
    private final String upiId;

    UpiPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

    void pay(){
        System.out.println("payment done by upi of " + amount + "by upiId " + upiId);
    }

}
