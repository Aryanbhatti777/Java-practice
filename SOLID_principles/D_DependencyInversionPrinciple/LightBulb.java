package SOLID_principles.D_DependencyInversionPrinciple;

public class LightBulb implements Switchable {
    
    @Override 
    public void turnOn() {
        System.out.println("Bulb is on ");
    }
}
