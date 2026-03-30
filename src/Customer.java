import java.util.ArrayList;
import java.util.List;
public class Customer<T> {
    private String customerId;
    private boolean isPremiumMember;
    private List<T> orderItems;

    public Customer(String customerId, boolean isPremiumMember) {
        this.customerId = customerId;
        this.isPremiumMember = isPremiumMember;
        this.orderItems = new ArrayList<>();
    }

    public String getCustomerId() {
        return customerId;
    }

    public boolean isPremiumMember() {
        return isPremiumMember;
    }

    public List<T> getOrderItems() {
        return orderItems;
    }

    public void addItem(T item) {
        orderItems.add(item);
    }

}
