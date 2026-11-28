package oops_practice.polymorphism;

abstract public class Payment {
    protected final double amount;
    
    Payment(double amount) {
        this.amount = amount;
    }
    
    abstract void pay();
    
    String getReceipt() {
        return "Reciept: Rs " + amount + " paid";
    }
}
