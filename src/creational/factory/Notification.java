package creational.factory;

/**
 * NOTIFICATION INTERFACE — the Product in Factory Method pattern.
 *
 * All notification types implement this contract. Client code only
 * ever depends on THIS interface — never on EmailNotification,
 * SMSNotification, etc. directly. That's the whole point.
 */
public interface Notification {

    /**
     * Send the notification to the intended recipient.
     * 
     * @param recipient Who to send to (email address, phone number, device token)
     * @param subject   Subject line (may be ignored by some types, e.g., SMS)
     * @param message   The message body
     */
    void send(String recipient, String subject, String message);

    /**
     * Returns the type name of this notification (for logging and display).
     */
    String getType();
}
