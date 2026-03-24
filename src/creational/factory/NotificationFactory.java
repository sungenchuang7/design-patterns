package creational.factory;

/**
 * NOTIFICATION FACTORY — the Factory in Factory Method pattern.
 *
 * This class centralizes the creation logic. Client code calls
 * NotificationFactory.create(type) and gets back a Notification.
 * The client never needs to know whether it has an EmailNotification,
 * SMSNotification, or PushNotification.
 *
 * ADDING A NEW NOTIFICATION TYPE:
 * 1. Create a new class implementing Notification (e.g., SlackNotification)
 * 2. Add a case here: "slack" → new SlackNotification()
 * 3. Done. No other code changes needed.
 */
public class NotificationFactory {

    // Private constructor: this is a utility class, not meant to be instantiated
    private NotificationFactory() {
    }

    /**
     * Creates and returns the appropriate Notification implementation.
     *
     * @param type One of: "email", "sms", "push"
     * @return A Notification ready to use
     * @throws IllegalArgumentException if the type is unknown
     */
    public static Notification create(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Notification type cannot be null");
        }

        return switch (type.toLowerCase().trim()) {
            case "email" -> new EmailNotification();
            case "sms" -> new SMSNotification();
            case "push" -> new PushNotification();
            default -> throw new IllegalArgumentException(
                    "Unknown notification type: '" + type + "'. " +
                            "Supported types: email, sms, push");
        };
    }
}
