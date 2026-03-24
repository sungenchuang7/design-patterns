package structural.adapter;

import java.math.BigDecimal;

/** Value object for a payment result */
public class PaymentResult {
    private final boolean success;
    private final String transactionId;
    private final String message;

    public PaymentResult(boolean success, String transactionId, String message) {
        this.success = success;
        this.transactionId = transactionId;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return String.format("PaymentResult{success=%s, txId='%s', message='%s'}",
                success, transactionId, message);
    }
}
