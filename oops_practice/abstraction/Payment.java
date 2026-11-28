package oops_practice.abstraction;

abstract public class Payment {
    protected final double amount;
    
    Payment(double amount) {
        this.amount = amount;
    }
    
    // If a child class is there for this class then that should override this method because this is abstract and ythis class should be abstract also

    abstract void pay();
    
    String getReceipt() {
        return "Reciept: Rs " + amount + " paid";
    }
}
