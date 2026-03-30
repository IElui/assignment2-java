import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
abstract class Perishable extends Products implements Refundable {
    private final LocalDate productionDate;
    private final LocalDate expirationDate;

    public Perishable(String name, double price, int quantity, LocalDate productionDate, LocalDate expirationDate, LocalDate checkoutDate) {
        super(name, price, quantity, false, checkoutDate);
        this.productionDate = productionDate;
        this.expirationDate = expirationDate;
    }

    public LocalDate getProductionDate() {
        return productionDate;
    }
    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    @Override
    public double getCheckoutPrice() {
        LocalDate checkoutDate = LocalDate.now();
        long elapsedDays = ChronoUnit.DAYS.between(productionDate, checkoutDate);
        long totalDays = ChronoUnit.DAYS.between(productionDate, expirationDate);
        double halfLife = totalDays / 2.0;
        if (elapsedDays >= halfLife) {
            return super.getPrice() * 0.5;
        } else {
            return super.getPrice();
        }
    }

    @Override
    public boolean canRefund(LocalDate refundDate) {
        return false;
    }

    @Override
    public String getRefundRejectedMessage(LocalDate refundDate) {
        return "Sorry, this item [" + getName() + "] is not refundable.";
    }
}
//Implement the following specific product classes:
//mike, vegetable 
class Milk extends Perishable {
    public Milk(String name, double price, int quantity,
                LocalDate productionDate, LocalDate expirationDate, LocalDate checkoutDate) {
        super(name, price, quantity, productionDate, expirationDate, checkoutDate);
    }
}

class Vegetable extends Perishable {
    public Vegetable(String name, double price, int quantity,
                     LocalDate productionDate, LocalDate expirationDate, LocalDate checkoutDate) {
        super(name, price, quantity, productionDate, expirationDate, checkoutDate);
    }
}

// The new item in Assigment 2 "Egg Tart"
// Shelf life: 0.5 day  (no actual expiry logic required in this assignment)
// Price: 10 HKD
// Non-refundable

class EggTart extends Perishable {
    public EggTart(String name, double price, int quantity,
                    LocalDate productionDate, LocalDate expirationDate, LocalDate checkoutDate) {
        super(name, 10.0, quantity, productionDate, expirationDate, checkoutDate);
    }
}
