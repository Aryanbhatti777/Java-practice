package exceptions;

// if extend Exception class then it is a checked exception and we have to handle it. using throws which function is calling it and use try catch

public class ItemNotFoundException extends Exception {
    
    ItemNotFoundException(String name) {
        super(name + " is not on the menu");
    }
    
}
