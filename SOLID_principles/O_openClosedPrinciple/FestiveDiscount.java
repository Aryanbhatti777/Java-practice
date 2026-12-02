package SOLID_principles.O_openClosedPrinciple;

public class FestiveDiscount implements Discount {
    
    @Override 
    public double apply(double amount) {
        return amount - 150;
    }
}
