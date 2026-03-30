import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CashierSystem {
    private static final double PREMIUM_MEMBER_DISCOUNT_RATE = 0.10; // 10%

    public static void main(String[] args) {
        CashierSystem cashierSystem = new CashierSystem();

        LocalDate purchaseDate = LocalDate.of(2026, 3, 3);
        boolean isPremiumMember = true;

        //customer 1
        Customer<Products> customer1 = new Customer<>("001", isPremiumMember);
        customer1.addItem(new Beverage("Cola", 8.0, 1, purchaseDate, LocalDate.of(2026, 3, 23)));
        customer1.addItem(new Book("The Little Prince", 100.0, 1, purchaseDate));
        customer1.addItem(new Clothes("Sock", 30.0, 1, false, purchaseDate));
        customer1.addItem(new Milk("Milk", 24.0, 1,
                LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 8), purchaseDate));
        customer1.addItem(new PackagedFood("Potato Chip", 12.0, 1, purchaseDate, LocalDate.of(2026, 3, 1))); // expired

        //Expected Output (S1):

        //Then, the system should calculate and display the total amount after applying all relevant discounts.
        //"The total payment amount is: ??? HKD"

        List<Products> validItems = cashierSystem.filterExpiredProducts(customer1.getOrderItems(), purchaseDate);

        double totalAmount = cashierSystem.calculateTotalAmount(validItems, isPremiumMember);
        System.out.printf("The total payment amount is: %.2f HKD%n", totalAmount);

        // Scenario 2 (S2)
        // The same customer requests a refund for the entire order on 2026-03-11.

        //Expected Output (S2):

        //Your system should first:

        //Reject refund for socks (non-refundable).
        //Output: "Sorry, the item [Sock] is not refundable."
        //Reject refund for milk (perishable items are non-refundable).
        //Output: "Sorry, this item [Milk] is not refundable."
        //Reject refund for cola (refund window exceeded - only 7-day refund policy for shelf products).
        //Output: "Sorry, the refund period of [Cola] has passed."
        LocalDate refundDate = LocalDate.of(2026, 3, 11);
        double refundAmount = cashierSystem.calculateRefundAmount(validItems, refundDate, isPremiumMember);
        System.out.printf("The total refunded amount is: %.2f HKD%n", refundAmount);
    }


    //The system should detect and reject the expired potato chips with an error message (the system should not crash):
    //"Error: The Potato Chip is expired. You cannot buy it."
    public List<Products> filterExpiredProducts(List<? extends Products> orderItems, LocalDate purchaseDate) {
        List<Products> validItems = new ArrayList<>();

        for (Products product : orderItems) {
            try {
                validateNotExpired(product, purchaseDate);
                validItems.add(product);
            } catch (ExpiredProductException e) {
                System.out.println(e.getMessage());
            }
        }
        return validItems;
    }

    private void validateNotExpired(Products product, LocalDate purchaseDate) throws ExpiredProductException {
        if (product.isExpired(purchaseDate)) {
            throw new ExpiredProductException(product.getExpiredMessage());
        }
    }

    

    public double calculateTotalAmount(List<? extends Products> orderItems, boolean isPremiumMember) {
        double totalAmount = 0.0;

        for (Products product : orderItems) {
            totalAmount += product.getCheckoutPrice() * product.getQuantity();
        }

        if (isPremiumMember) {
            totalAmount *= (1 - PREMIUM_MEMBER_DISCOUNT_RATE);
        }

        return totalAmount;
    }

    public double calculateRefundAmount(List<? extends Products> orderItems, LocalDate refundDate, boolean isPremiumMember) {
        double totalRefund = 0.0;

        for (Products product : orderItems) {
            if (!(product instanceof Refundable refundable)) {
                System.out.println("Sorry, the item [" + product.getName() + "] is not refundable.");
                continue;
            }

            if (!refundable.canRefund(refundDate)) {
                System.out.println(refundable.getRefundRejectedMessage(refundDate));
                continue;
            }

            double lineRefund = product.getCheckoutPrice() * product.getQuantity();
            if (isPremiumMember) {
                lineRefund *= (1 - PREMIUM_MEMBER_DISCOUNT_RATE);
            }
            totalRefund += lineRefund;
        }

        return totalRefund;
    }
}
