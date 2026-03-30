// in here mainly for the receipt, but I have not implemented it yet, so I just leave it empty for now. I will implement it in the next assignment when we need to print the receipt.
// //Customer 001 (premium member) to buy products and checkout order. 
// After successful checkout, the system writes the receipt to a text file, named like:  
// receipt_20260303_153034_001.txt. (receipt_YYYYMMDD_HHMMss_CustomerID.txt)
// 001 requests for refund.
// Use the receipt file generated above to reconstruct the order. Then proceed with the same refund rules
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Receipt {
    private String customerId;
    private LocalDate checkoutDate;
    private StringBuilder items;

    public Receipt(String customerId) {
        this.customerId = customerId;
        this.checkoutDate = LocalDate.now();
        this.items = new StringBuilder();
    }

    // the addItem method would apply in the customer checkout array 
    public void addItem(String itemName, double price) {
        items.append(itemName).append(": $").append(price).append("\n");
    }

    public void printReceipt() {
        String fileName = "receipt_" + checkoutDate.format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + "_" + customerId + ".txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("Customer ID: " + customerId + "\n");
            writer.write("Checkout Date: " + checkoutDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + "\n");
            writer.write("Items:\n" + items.toString());
            System.out.println("Receipt printed to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing receipt: " + e.getMessage());
        }
    }
}
