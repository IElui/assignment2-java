import java.time.LocalDate;

public interface Expirable {
    double getCheckoutPrice();

    // default: non-expiring product
    default LocalDate getExpirationDate() {
        return null;
    }

    default boolean isExpired(LocalDate onDate) {
        LocalDate exp = getExpirationDate();
        return exp != null && exp.isBefore(onDate);
    }

    default String getExpiredMessage() {
        if (this instanceof Products p) {
            return "Error: The " + p.getName() + " is expired. You cannot buy it.";
        }
        return "Error: Product is expired. You cannot buy it.";
    }
}
