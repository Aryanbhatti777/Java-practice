package lambdas;

import java.util.Comparator;

public class PriceComparator implements Comparator<MenuItem> {
    
    @Override 
    public int compare(MenuItem a, MenuItem b) {
        return a.getPrice() < b.getPrice() ? -1 : (a.getPrice() > b.getPrice() ? 1 : 0);
    }

}
