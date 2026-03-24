package behavioral.observer;

/**
 * CONCRETE OBSERVER: Audit Logger
 * Logs every price change to a persistent audit trail.
 */
public class AuditLogger implements Observer {

    private int logCount = 0;

    @Override
    public void update(StockEvent event) {
        logCount++;
        System.out.printf("  [📋 Audit Log #%d] %s: %.2f → %.2f (%.2f%%)%n",
                logCount,
                event.getSymbol(),
                event.getPreviousPrice(),
                event.getCurrentPrice(),
                event.getChangePercent());
    }

    public int getLogCount() {
        return logCount;
    }
}
