package structural.adapter;

import java.math.BigDecimal;

/**
 * ADAPTER PATTERN — Demo
 *
 * Our checkout system only knows about PaymentGateway.
 * We plug in the LegacyPaymentAdapter and it "just works."
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        ADAPTER PATTERN DEMO          ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────
        // Wire up: wrap the legacy processor in an adapter
        // This is done once at configuration / DI setup time.
        // ─────────────────────────────────────────────────────────────────
        LegacyPaymentProcessor legacyProcessor = new LegacyPaymentProcessor();
        PaymentGateway gateway = new LegacyPaymentAdapter(legacyProcessor); // adapter plugged in!

        System.out.println("── Processing a payment ──");
        PaymentRequest request = new PaymentRequest(
                "4111111111111111", // Visa test card
                "12/28",
                "123",
                new BigDecimal("99.99"),
                "USD",
                "Order #ORD-2024-001 — 2x Coffee Mug");

        // Checkout code calls the modern interface — no legacy code visible here
        PaymentResult result = gateway.pay(request);
        System.out.println("  Result: " + result);

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // Refund
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Issuing a refund ──");
        PaymentResult refund = gateway.refund("TXN-A1B2C3D4", new BigDecimal("99.99"));
        System.out.println("  Result: " + refund);

        System.out.println();
        System.out.println("The checkout system never imported LegacyPaymentProcessor.");
        System.out.println("Swap the adapter for a Stripe/PayPal adapter → zero application code changes. ✅");
    }
}
