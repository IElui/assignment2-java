import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
abstract class Duration extends Products implements Refundable {
    public Duration(String name, double price, int quantity, boolean refundable, LocalDate checkoutDate) {
        super(name, price, quantity, refundable, checkoutDate);
    }
    
    @Override
    public boolean canRefund(LocalDate refundDate) {
        if (!isRefundable()) {
            return false;
        }

        long days = ChronoUnit.DAYS.between(getCheckoutDate(), refundDate);
        return days >= 0 && days <= 30;
    } 
} 

class Book extends Duration {
    public Book(String name, double price, int quantity, LocalDate checkoutDate) {
        super(name, price, quantity, true, checkoutDate);
    }
}

class Appliance extends Duration {
    public Appliance(String name, double price, int quantity, LocalDate checkoutDate) {
        super(name, price, quantity, true, checkoutDate);
    }
}

class Clothes extends Duration {
    public Clothes(String name, double price, int quantity, boolean refundable, LocalDate checkoutDate) {
        super(name, price, quantity, refundable, checkoutDate);
    }
}
