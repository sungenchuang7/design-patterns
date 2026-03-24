package creational.factory;

/**
 * FACTORY METHOD PATTERN — Demo
 *
 * Scenario: A user signs up. We need to notify them based on their
 * preferred notification channel. The notification type comes from
 * user preferences (could be a DB value, config, etc.)
 *
 * Key observation: the sendNotification() method never imports or
 * mentions EmailNotification, SMSNotification, or PushNotification.
 * It only knows about the Notification interface. That's loose coupling.
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     FACTORY METHOD PATTERN DEMO      ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────
        // The client code calls the factory with a type string.
        // It doesn't know or care which class it gets back.
        // ─────────────────────────────────────────────────────────────────

        System.out.println("Scenario: User just registered. Sending welcome notification.\n");

        // Imagine these come from a user preferences database
        String[][] users = {
                { "alice@example.com", "email", "alice@example.com" },
                { "+1-555-0100", "sms", "+1-555-0100" },
                { "device-abc-123", "push", "device-abc-123" },
        };

        for (String[] user : users) {
            String recipient = user[0];
            String channelType = user[1];
            String destination = user[2];

            // Factory creates the right Notification — client code stays the same
            Notification notification = NotificationFactory.create(channelType);

            System.out.println("Created: " + notification.getType() + " notification");
            notification.send(
                    destination,
                    "Welcome to MyApp!",
                    "Hi! Your account has been successfully created. Enjoy the app.");
        }

        // ─────────────────────────────────────────────────────────────────
        // Notice: the sendNotification() method below works without
        // knowing which concrete type it receives.
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Polymorphic dispatch ──");
        System.out.println("Calling the same method regardless of notification type:\n");

        String[] types = { "email", "sms", "push" };
        for (String type : types) {
            Notification n = NotificationFactory.create(type);
            sendWelcomeTo(n, "user@test.com");
        }

        // ─────────────────────────────────────────────────────────────────
        // Error handling
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Error Handling ──");
        try {
            NotificationFactory.create("telegram"); // not supported yet
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }

    /**
     * This method works with ANY Notification type.
     * It doesn't know (or care) if it's Email, SMS, or Push.
     * This is the power of programming to an interface.
     */
    private static void sendWelcomeTo(Notification notification, String recipient) {
        notification.send(recipient, "Hello!", "Welcome to our platform.");
    }
}
