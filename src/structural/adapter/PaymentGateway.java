package structural.adapter;

import java.math.BigDecimal;

/**
 * THE MODERN INTERFACE (the "Target") that our application expects.
 *
 * Our new system was designed around PaymentGateway. All payment code
 * in our app calls this interface — we don't want to change all of that
 * just because we're using a legacy processor.
 */
public interface PaymentGateway {

    /**
     * Process a payment request.
     * 
     * @param request A structured payment request object
     * @return A PaymentResult with success flag and details
     */
    PaymentResult pay(PaymentRequest request);

    /**
     * Refund a previously processed payment.
     * 
     * @param transactionId The ID of the transaction to refund
     * @param amount        Amount to refund (partial refunds allowed)
     * @return A PaymentResult indicating refund status
     */
    PaymentResult refund(String transactionId, BigDecimal amount);
}
