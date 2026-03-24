package behavioral.observer;

/**
 * CONCRETE OBSERVER: Stock Display Panel
 * Shows current price and percentage change on a display.
 */
public class StockDisplayPanel implements Observer {

    private final String displayName;

    public StockDisplayPanel(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public void update(StockEvent event) {
        String arrow = event.isIncrease() ? "▲" : "▼";
        String color = event.isIncrease() ? "GREEN" : "RED";
        System.out.printf("  [%s] %s %s $%.2f (%s%.2f%%) [%s]%n",
                displayName,
                event.getSymbol(),
                arrow,
                event.getCurrentPrice(),
                event.isIncrease() ? "+" : "",
                event.getChangePercent(),
                color);
    }
}
