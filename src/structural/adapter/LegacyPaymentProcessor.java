package structural.adapter;

/**
 * THE OLD/INCOMPATIBLE CLASS (the "Adaptee")
 *
 * This is a legacy payment processor from an old vendor. Its API is
 * completely different from what our modern system expects. We cannot
 * change this class (it's a third-party library, or too risky to modify).
 *
 * Notice it uses positional card fields, a float for the amount (bad!),
 * and returns an int status code instead of a result object.
 */
public class LegacyPaymentProcessor {

    public int processCard(String cardNumber, String expiryDate,
            String cvv, float amount, String currency) {
        System.out.println("  [LegacyProcessor] Processing card: ****"
                + cardNumber.substring(Math.max(0, cardNumber.length() - 4)));
        System.out.printf("  [LegacyProcessor] Amount: %.2f %s%n", amount, currency);
        System.out.println("  [LegacyProcessor] Status: 200 (OK)");
        return 200; // 200 = success, 400 = invalid card, 500 = declined
    }

    public String getProcessorVersion() {
        return "LegacyProcessor v1.2 (circa 2008)";
    }
}
