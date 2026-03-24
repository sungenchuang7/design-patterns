package behavioral.observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * SUBJECT — StockMarket
 *
 * Maintains a list of observers and notifies them whenever stock prices change.
 * Observers register with addObserver() and are removed with removeObserver().
 *
 * The market doesn't know or care what the observers DO with the data.
 * It just fires events. Observers decide their own reaction.
 * This is LOOSE COUPLING: subject and observers only know about interfaces.
 */
public class StockMarket {

    private final List<Observer> observers = new ArrayList<>();
    private final Map<String, Double> stockPrices = new HashMap<>();

    // ── Observer management ───────────────────────────────────────────────

    public void addObserver(Observer observer) {
        observers.add(observer);
        System.out.println("[Market] Observer registered: " + observer.getClass().getSimpleName());
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
        System.out.println("[Market] Observer unregistered: " + observer.getClass().getSimpleName());
    }

    // ── Business logic ────────────────────────────────────────────────────

    /**
     * Update a stock price. If it changes, notify all observers.
     */
    public void setStockPrice(String symbol, double newPrice) {
        double previousPrice = stockPrices.getOrDefault(symbol, 0.0);
        stockPrices.put(symbol, newPrice);

        if (previousPrice != newPrice) {
            System.out.printf("%n[Market] %s price changed: $%.2f → $%.2f%n",
                    symbol, previousPrice, newPrice);
            notifyObservers(new StockEvent(symbol, previousPrice, newPrice));
        }
    }

    public double getStockPrice(String symbol) {
        return stockPrices.getOrDefault(symbol, 0.0);
    }

    // ── Notification ──────────────────────────────────────────────────────

    private void notifyObservers(StockEvent event) {
        // Every registered observer gets notified — they decide what to do
        for (Observer observer : observers) {
            observer.update(event);
        }
    }
}
