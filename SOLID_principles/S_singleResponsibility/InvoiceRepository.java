package SOLID_principles.S_singleResponsibility;

public class InvoiceRepository {
    
    void save(Invoice invoice) {
        System.out.println("MYSQL: INSERT INTO invoices VALUES (...)");
    }
}