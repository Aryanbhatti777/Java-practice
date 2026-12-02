package SOLID_principles.I_InterfaceSegregationPrinciple;

public class Human implements Workable, Eatable {
    
    @Override 
    public void work() {
        System.out.println("Human works");
    }

    @Override 
    public void eat() {
        System.out.println("Human eats");
    }

}
