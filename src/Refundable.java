import java.time.LocalDate;


// this interface is implemented by products that are refundable
public interface Refundable {

    //for each item sould be not refundable 
    //the case of dairy products, the refund is rejected if the refund date is after the 30 dates
    //intimate clothing, the refund is rejected 
    //the case of perishable products, the refund is rejected if the refund date is after the 7 dates
    boolean canRefund(LocalDate refundDate);

    default String getRefundRejectedMessage() {
        return "Sorry, the item [" + ((Products)this).getName() + "] is not refundable.";
    }

    default String getRefundRejectedMessage(LocalDate refundDate) {
        return getRefundRejectedMessage();
    }
}
