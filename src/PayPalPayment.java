/**
 * PayPal payment strategy
 * Handles PayPal email validation
 */
public class PayPalPayment implements PaymentStrategy {
    private final String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.printf("Processing PayPal payment of $%.2f for %s%n", amount, email);

        // Validate email and process
        boolean success = email != null && email.contains("@") && amount > 0;
        System.out.println(success ? "[SUCCESS] Payment successful!" : "[FAILED] Payment failed!");
        return success;
    }

    @Override
    public String getPaymentMethod() {
        return "PayPal";
    }
}