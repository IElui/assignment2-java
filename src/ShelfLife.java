import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

abstract class ShelfLife extends Products implements Refundable {
    private final LocalDate expirationDate;

    public ShelfLife(String name, double price, int quantity, boolean refundable, LocalDate checkoutDate, LocalDate expirationDate) {
        super(name, price, quantity, refundable, checkoutDate);
        this.expirationDate = expirationDate;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }
    

    // For perishable products, the refund is rejected if the refund date is after the 7 days
    @Override
    public boolean canRefund(LocalDate refundDate) {
        if (!isRefundable()) return false;
        long days = ChronoUnit.DAYS.between(getCheckoutDate(), refundDate);
        return days >= 0 && days <= 7;
    } 
    // For perishable products, if the product is within 30 days of expiration, a 30% discount is applied to the checkout price.
    // This method is overridden in the Expirable interface to calculate the checkout price based on the expiration date.
    @Override
    public double getCheckoutPrice() {
        if (ChronoUnit.DAYS.between(getCheckoutDate(),getExpirationDate()) <=30) {
            return super.getPrice() * 0.7;
        } else {
            return super.getPrice();
        }
    }
    @Override
    public String getRefundRejectedMessage(LocalDate refundDate) {
        if (!isRefundable()) {
            return "Sorry, the item [" + getName() + "] is not refundable.";
        }
        long days = ChronoUnit.DAYS.between(getCheckoutDate(), refundDate);
        if (days < 0 || days > 7) {
            return "Sorry, the refund period of [" + getName() + "] has passed.";
        }
        return "";
    }
}

// Follow to the assignment requirement, the following specific product classes are implemented:
// PackagedFood, Beverage
class PackagedFood extends ShelfLife {
    public PackagedFood(String name, double price, int quantity, LocalDate checkoutDate, LocalDate expirationDate) {
        super(name, price, quantity, false, checkoutDate, expirationDate);
    }
}

class Beverage extends ShelfLife {
    public Beverage(String name, double price, int quantity, LocalDate checkoutDate, LocalDate expirationDate) {
        super(name, price, quantity, true, checkoutDate, expirationDate);
    }
}