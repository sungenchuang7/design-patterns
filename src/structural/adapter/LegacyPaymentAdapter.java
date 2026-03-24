package structural.adapter;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * THE ADAPTER — bridges LegacyPaymentProcessor to the PaymentGateway interface.
 *
 * This class:
 * 1. Implements PaymentGateway (so our app code treats it as a modern gateway)
 * 2. Holds a reference to LegacyPaymentProcessor (the adaptee)
 * 3. Translates every PaymentGateway call into LegacyPaymentProcessor calls
 *
 * Our application code calls pay(PaymentRequest) — it has no idea it's
 * talking to a legacy system underneath. The adapter handles all translation:
 * - BigDecimal → float conversion
 * - structured PaymentRequest → positional parameters
 * - int status code → PaymentResult object
 *
 * UML:
 *
 * App code ──uses──► PaymentGateway (interface)
 * △
 * │ implements
 * LegacyPaymentAdapter
 * │ uses (wraps)
 * ▼
 * LegacyPaymentProcessor
 */
public class LegacyPaymentAdapter implements PaymentGateway {

    // The adaptee: the legacy system we're wrapping
    private final LegacyPaymentProcessor legacyProcessor;

    public LegacyPaymentAdapter(LegacyPaymentProcessor legacyProcessor) {
        this.legacyProcessor = legacyProcessor;
    }

    @Override
    public PaymentResult pay(PaymentRequest request) {
        System.out.println("  [Adapter] Translating PaymentRequest → LegacyProcessor call");
        System.out.println("  [Adapter] Using: " + legacyProcessor.getProcessorVersion());

        // Translation: BigDecimal → float (lossy, but legacy requires it)
        float legacyAmount = request.getAmount().floatValue();

        int statusCode = legacyProcessor.processCard(
                request.getCardNumber(),
                request.getExpiryDate(),
                request.getCvv(),
                legacyAmount,
                request.getCurrency());

        // Translation: int status code → PaymentResult
        boolean success = (statusCode == 200);
        String txId = success ? "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase() : null;
        String message = success ? "Payment processed successfully" : "Payment failed (code: " + statusCode + ")";

        return new PaymentResult(success, txId, message);
    }

    @Override
    public PaymentResult refund(String transactionId, BigDecimal amount) {
        // LegacyProcessor has no refund API — we simulate it
        System.out.println("  [Adapter] Legacy processor has no refund API.");
        System.out.println("  [Adapter] Routing refund for txn " + transactionId + " via manual queue.");
        return new PaymentResult(true, "REFUND-" + transactionId, "Refund queued for processing");
    }
}
