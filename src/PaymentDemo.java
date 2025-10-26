/**
 * Demo class to test Strategy Pattern
 * Shows how to use different payment methods
 */
public class PaymentDemo {
    public static void main(String[] args) {
        // Create payment processor
        PaymentProcessor processor = new PaymentProcessor();

        System.out.println("=== Strategy Pattern Demo ===\n");

        // Test Credit Card payment
        processor.setPaymentStrategy(new CreditCardPayment("1234567812345678", "John Doe"));
        processor.executePayment(150.75);

        // Test PayPal payment
        processor.setPaymentStrategy(new PayPalPayment("john@example.com"));
        processor.executePayment(89.99);

        // Test Crypto payment
        processor.setPaymentStrategy(new CryptoPayment("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa", "Bitcoin"));
        processor.executePayment(250.50);

        // Test error case - no strategy selected
        System.out.println("\nTesting error handling:");
        try {
            PaymentProcessor badProcessor = new PaymentProcessor();
            badProcessor.executePayment(100.00);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n=== Demo Completed ===");
    }
}