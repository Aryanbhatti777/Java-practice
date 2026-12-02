package SOLID_principles.L_LiskovSubstitutionPrinciple;

public class Bird {
    
    // Only what all birds do

    void eat() {
        System.out.println(getClass().getSimpleName() + " eats");
    }
}
