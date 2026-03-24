package creational.factory;

/**
 * CONCRETE PRODUCT: Email Notification
 *
 * One of the concrete implementations of the Notification interface.
 * The factory creates this when type = "email".
 */
public class EmailNotification implements Notification {

    @Override
    public void send(String recipient, String subject, String message) {
        System.out.println("📧 Sending EMAIL");
        System.out.println("   To:      " + recipient);
        System.out.println("   Subject: " + subject);
        System.out.println("   Body:    " + message);
        System.out.println("   [SMTP connection established → message delivered]\n");
    }

    @Override
    public String getType() {
        return "EMAIL";
    }
}
