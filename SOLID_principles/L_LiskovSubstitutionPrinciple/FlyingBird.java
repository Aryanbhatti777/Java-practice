package SOLID_principles.L_LiskovSubstitutionPrinciple;

public class FlyingBird extends Bird{
    
    void fly() {
        System.out.println(getClass().getSimpleName() + " Flies");
    }
}
