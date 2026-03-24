package behavioral.observer;

/**
 * OBSERVER INTERFACE
 *
 * All observers implement this. When the Subject (StockMarket) changes,
 * it calls update() on all registered observers with the new data.
 *
 * The Observer pattern is also known as:
 * - Publish/Subscribe (pub/sub)
 * - Event listener pattern
 * - Reactive programming's foundation
 *
 * UML:
 *
 * «interface» «interface»
 * Observer ◄────────────── Subject
 * ─────────── ──────────────────────
 * + update(event) + addObserver(Observer)
 * △ + removeObserver(Observer)
 * │ + notifyObservers()
 * ┌────┼────┐ △
 * │ │ │ │
 * Display Mobile Logger StockMarket
 * Panel Alert
 */
public interface Observer {
    /**
     * Called when the subject's state changes.
     * 
     * @param event A StockEvent containing the new stock data
     */
    void update(StockEvent event);
}
