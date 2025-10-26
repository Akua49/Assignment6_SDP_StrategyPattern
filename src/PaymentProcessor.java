/**
 * Context class that uses payment strategies
 * Can switch strategies at runtime
 */
public class PaymentProcessor {
    private PaymentStrategy paymentStrategy;

    /**
     * Set current payment strategy
     */
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
        System.out.println("Payment method set to: " + strategy.getPaymentMethod());
    }

    /**
     * Execute payment with current strategy
     */
    public boolean executePayment(double amount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("No payment method selected!");
        }

        System.out.println("\n--- Processing Payment ---");
        return paymentStrategy.processPayment(amount);
    }
}