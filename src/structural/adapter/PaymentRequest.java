package structural.adapter;

import java.math.BigDecimal;

/** Value object for a payment request */
public class PaymentRequest {
    private final String cardNumber;
    private final String expiryDate;
    private final String cvv;
    private final BigDecimal amount;
    private final String currency;
    private final String description;

    public PaymentRequest(String cardNumber, String expiryDate, String cvv,
            BigDecimal amount, String currency, String description) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
        this.amount = amount;
        this.currency = currency;
        this.description = description;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public String getCvv() {
        return cvv;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getDescription() {
        return description;
    }
}
