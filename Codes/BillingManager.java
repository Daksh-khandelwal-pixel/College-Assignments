import java.util.Scanner;

/**
 * Class: ConsumerInvoice
 * Concept: Encapsulation & Logic Modularization
 * 
 * This class acts as a template. By using 'private' variables, we ensure 
 * that the data can only be modified through the constructor, making it "Tamper-Proof."
 */
class ConsumerInvoice {
    private String customerName;
    private int unitsConsumed;

    // Constructor: The entry point for data. 
    // It maps the local variables to the class fields using 'this'.
    public ConsumerInvoice(String customerName, int unitsConsumed) {
        this.customerName = customerName;
        this.unitsConsumed = unitsConsumed;
    }

    /**
     * The "Slab" Logic: This is the industry standard.
     * Instead of a flat multiplication, we calculate cost in chunks (slabs).
     */
    public double computeTotalPayable() {
        double totalAmount = 0;

        if (unitsConsumed <= 100) {
            totalAmount = unitsConsumed * 5;
        } else if (unitsConsumed <= 200) {
            // Pay 5 for the first 100, and 7 for the units over 100
            totalAmount = (100 * 5) + (unitsConsumed - 100) * 7;
        } else if (unitsConsumed <= 300) {
            // Pay 5 for first 100, 7 for next 100, and 8 for units over 200
            totalAmount = (100 * 5) + (100 * 7) + (unitsConsumed - 200) * 8;
        } else {
            // Peak usage pricing: 10 per unit for anything over 300
            totalAmount = (100 * 5) + (100 * 7) + (100 * 8) + (unitsConsumed - 300) * 10;
        }
        return totalAmount;
    }

    // UI Method: Separates the logic (math) from the presentation (printing).
    public void generateStatement() {
        System.out.println("\n================================");
        System.out.println("   ELECTRICITY UTILITY INVOICE  ");
        System.out.println("================================");
        System.out.println("Customer   : " + customerName);
        System.out.println("Consumption: " + unitsConsumed + " Units");
        System.out.println("--------------------------------");
        System.out.println("NET PAYABLE: ₹" + computeTotalPayable());
        System.out.println("================================");
    }
}

public class BillingManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Units Consumed: ");
        int units = scanner.nextInt();

        // Object Instantiation: Bringing the blueprint to life.
        ConsumerInvoice invoice = new ConsumerInvoice(name, units);
        
        // Execution
        invoice.generateStatement();
        
        // Clean-up: Closing the data stream to save system resources.
        scanner.close();
    }
}