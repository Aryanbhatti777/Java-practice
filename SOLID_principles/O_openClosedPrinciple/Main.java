package SOLID_principles.O_openClosedPrinciple;

public class Main {
    
    public static void main(String[] args) {
        
        System.out.println("Premium: " + new DiscountCalculator(new PremiumDiscount()).finalPrice(1000));
        System.out.println("Festive: " + new DiscountCalculator(new FestiveDiscount()).finalPrice(1000));
    }
}
