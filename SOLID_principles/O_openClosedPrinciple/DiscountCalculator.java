package SOLID_principles.O_openClosedPrinciple;

public class DiscountCalculator {
    
    private final Discount discount;

    DiscountCalculator(Discount discount) {
        this.discount = discount;
    }

    double finalPrice(double amount) {
        return discount.apply(amount);
    }
}
