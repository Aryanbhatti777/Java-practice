package oops_practice.inheritance;

public class UpiPayment extends Payment{
    
    private final String upiId;

    UpiPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

}
