package SOLID_principles.L_LiskovSubstitutionPrinciple;

import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        
        List<Bird> birds = List.of(new Sparrow(), new Penguin());
        for (Bird bird : birds) {
            bird.eat();
        }

        List<FlyingBird> flyers = List.of(new Sparrow());
        for (FlyingBird bird : flyers) {
            bird.fly();
        }
        
        new Penguin().swim();
    }
}
