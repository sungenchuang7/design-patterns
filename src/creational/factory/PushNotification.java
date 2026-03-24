package creational.factory;

/**
 * CONCRETE PRODUCT: Push Notification
 *
 * Push notifications go to a mobile device token via FCM/APNs.
 * Title corresponds to subject. Body is the message.
 */
public class PushNotification implements Notification {

    @Override
    public void send(String recipient, String subject, String message) {
        System.out.println("🔔 Sending PUSH NOTIFICATION");
        System.out.println("   Device Token: " + recipient);
        System.out.println("   Title:        " + subject);
        System.out.println("   Body:         " + message);
        System.out.println("   [FCM/APNs → device]\n");
    }

    @Override
    public String getType() {
        return "PUSH";
    }
}
