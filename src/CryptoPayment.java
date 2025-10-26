/**
 * Cryptocurrency payment strategy
 * Handles crypto wallet transactions
 */
public class CryptoPayment implements PaymentStrategy {
    private final String walletAddress;
    private final String cryptoType;

    public CryptoPayment(String walletAddress, String cryptoType) {
        this.walletAddress = walletAddress;
        this.cryptoType = cryptoType;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.printf("Processing %s payment of $%.2f%n", cryptoType, amount);

        // Validate wallet and process
        boolean success = walletAddress != null && walletAddress.length() > 20 && amount > 0;
        System.out.println(success ? "[SUCCESS] Payment successful!" : "[FAILED] Payment failed!");;
        return success;
    }

    @Override
    public String getPaymentMethod() {
        return cryptoType + " Crypto";
    }
}