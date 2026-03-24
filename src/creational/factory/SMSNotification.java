package creational.factory;

/**
 * CONCRETE PRODUCT: SMS Notification
 *
 * SMS doesn't use a subject line. It also has a 160-character limit
 * that we enforce here. This logic is self-contained — the factory
 * and client code don't need to know about it.
 */
public class SMSNotification implements Notification {

    private static final int SMS_CHAR_LIMIT = 160;

    @Override
    public void send(String recipient, String subject, String message) {
        // SMS ignores the subject and enforces a character limit
        String smsBody = message.length() > SMS_CHAR_LIMIT
                ? message.substring(0, SMS_CHAR_LIMIT - 3) + "..."
                : message;

        System.out.println("📱 Sending SMS");
        System.out.println("   To:      " + recipient);
        System.out.println("   Message: " + smsBody);
        if (message.length() > SMS_CHAR_LIMIT) {
            System.out.println("   [Warning: message truncated to " + SMS_CHAR_LIMIT + " chars]");
        }
        System.out.println("   [SMS gateway → carrier → delivered]\n");
    }

    @Override
    public String getType() {
        return "SMS";
    }
}
