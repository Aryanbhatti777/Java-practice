package SOLID_principles.S_singleResponsibility;

import java.util.Map;

public class InvoicePrinter {
    
    void print(Invoice invoice) {
        System.out.println("INVOICE for " + invoice.getCustomer());
        for (Map.Entry<String, Integer> e : invoice.getItems().entrySet()) {
            System.out.println(" " + e.getKey() + " Rs " + e.getValue());
        }
        System.out.println(" Total with GST: Rs " + invoice.total());
    }
}
