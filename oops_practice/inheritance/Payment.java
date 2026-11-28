package oops_practice.inheritance;

public class Payment {
    protected final double amount;
    
    Payment(double amount){
        this.amount = amount;
    }
    
    String getReceipt() {
        return "Reciept: Rs " + amount + " paid";
    }
}
