/**
 * Credit card payment strategy
 * Handles card validation and processing
 */
public class CreditCardPayment implements PaymentStrategy {
    private final String cardNumber;
    private final String cardHolder;

    public CreditCardPayment(String cardNumber, String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.printf("Processing credit card payment of $%.2f for %s%n", amount, cardHolder);

        // Validate card and process
        boolean success = validateCard() && amount > 0;
        System.out.println(success ? "[SUCCESS] Payment successful!" : "[FAILED] Payment failed!");
        return success;
    }

    @Override
    public String getPaymentMethod() {
        return "Credit Card";
    }

    // Validate card number format
    private boolean validateCard() {
        return cardNumber != null && cardNumber.length() == 16;
    }
}