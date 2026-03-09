import java.time.LocalDate;

public abstract class Products implements Expirable {
    private String name;
    private double price;
    private int quantity;
    private boolean refundable;
    LocalDate checkoutDate;

    public Products(String name, double price, int quantity, boolean refundable, LocalDate checkoutDate) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.refundable = refundable;
        this.checkoutDate = checkoutDate;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isRefundable() {
        return refundable;
    }
    
    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    @Override
    public double getCheckoutPrice() {
        return price;
    }
    

}



