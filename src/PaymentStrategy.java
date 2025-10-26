/**
 * Strategy interface for payment methods
 * All payment strategies must implement this
 */
public interface PaymentStrategy {
    /**
     * Process payment with given amount
     * @return true if payment successful
     */
    boolean processPayment(double amount);

    /**
     * Get name of payment method
     */
    String getPaymentMethod();
}