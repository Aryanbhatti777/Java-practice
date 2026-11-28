package oops_practice.method_overriding;

public class Payment {
    
    protected final double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void pay() {
        System.out.println("Paying Rs. " + amount);
    }
    
    // final keyword prevent method to override
    
    final String getRecipet() {
        
        return "Reciept: Rs " + amount + " paid";
    }
}
