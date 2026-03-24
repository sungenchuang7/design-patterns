package behavioral.observer;

/** Immutable event object passed to all observers when stock prices change. */
public class StockEvent {
    private final String symbol;
    private final double previousPrice;
    private final double currentPrice;

    public StockEvent(String symbol, double previousPrice, double currentPrice) {
        this.symbol = symbol;
        this.previousPrice = previousPrice;
        this.currentPrice = currentPrice;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPreviousPrice() {
        return previousPrice;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public double getChangePercent() {
        if (previousPrice == 0)
            return 0;
        return ((currentPrice - previousPrice) / previousPrice) * 100;
    }

    public boolean isIncrease() {
        return currentPrice > previousPrice;
    }
}
