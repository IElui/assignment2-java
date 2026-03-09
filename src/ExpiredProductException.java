//Custom Exception Handling:  
// Define a custom exception ExpiredProductException to handle cases 
// where a customer accidentally attempts to purchase expired products.
public class ExpiredProductException extends Exception {
    public ExpiredProductException(String message) {
        super(message);
    }
}
