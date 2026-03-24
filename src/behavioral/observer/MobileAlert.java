package behavioral.observer;

/**
 * CONCRETE OBSERVER: Mobile Alert
 * Sends a push notification when a stock moves more than a threshold.
 */
public class MobileAlert implements Observer {

    private final String phoneNumber;
    private final double alertThresholdPercent;

    public MobileAlert(String phoneNumber, double alertThresholdPercent) {
        this.phoneNumber = phoneNumber;
        this.alertThresholdPercent = alertThresholdPercent;
    }

    @Override
    public void update(StockEvent event) {
        double change = Math.abs(event.getChangePercent());
        if (change >= alertThresholdPercent) {
            String direction = event.isIncrease() ? "surged" : "dropped";
            System.out.printf("  [📱 Alert → %s] %s has %s %.1f%%! Now at $%.2f%n",
                    phoneNumber,
                    event.getSymbol(),
                    direction,
                    change,
                    event.getCurrentPrice());
        }
        // Below threshold: silently ignore
    }
}
