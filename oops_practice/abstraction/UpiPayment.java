package oops_practice.abstraction;

public class UpiPayment extends Payment implements Refundable{
    
    private final String upiId;

    UpiPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

    // override method of super class

    void pay() {
        System.out.println("Rs. paid " + amount + " by " + upiId);
    };

    // by default the interface was public and we made it default here so we have to use public before overriding it.

    @Override 
    public void refund() {
        System.out.println("refunded Rs. " + amount + " to " + upiId);
    }

}
