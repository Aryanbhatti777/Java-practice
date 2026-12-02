package SOLID_principles.I_InterfaceSegregationPrinciple;

public class Robot implements Workable{
    
    @Override 
    public void work(){
        System.out.println("Robot works");
    }
}
