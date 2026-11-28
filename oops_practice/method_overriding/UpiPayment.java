package oops_practice.method_overriding;

public class UpiPayment extends Payment {
    
    private final String upiId;

    UpiPayment(double amount, String upiId) {
        super(amount);

        this.upiId = upiId;
    }

    @Override // To tell java compiler to help override the method
    void pay() {
        System.out.println("Paid Rs " + amount + "using UPI" + upiId);
    }

    // @Override 
    // String getRecipet() {
        
    //     return "Reciept: Rs " + amount + " paid";
    // }
}
