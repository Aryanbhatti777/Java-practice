package oops_practice.abstraction;

public class CashOnDelivery extends Payment{
    
    CashOnDelivery(double amount) {
        super(amount);
    }
    
    @Override 
    void pay(){}
}
