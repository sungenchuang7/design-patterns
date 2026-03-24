package behavioral.observer;

/**
 * OBSERVER PATTERN — Demo
 *
 * StockMarket fires events. Multiple observers react independently.
 * The market doesn't know what each observer does — loose coupling.
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       OBSERVER PATTERN DEMO          ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────
        // Set up the subject and observers
        // ─────────────────────────────────────────────────────────────────
        StockMarket market = new StockMarket();

        StockDisplayPanel tradingDesk = new StockDisplayPanel("Trading Desk");
        StockDisplayPanel lobbyScreen = new StockDisplayPanel("Lobby Screen");
        MobileAlert aliceAlert = new MobileAlert("+1-555-0101", 5.0); // alert on 5%+ moves
        MobileAlert bobAlert = new MobileAlert("+1-555-0202", 2.0); // alert on 2%+ moves
        AuditLogger auditLogger = new AuditLogger();

        market.addObserver(tradingDesk);
        market.addObserver(lobbyScreen);
        market.addObserver(aliceAlert);
        market.addObserver(bobAlert);
        market.addObserver(auditLogger);

        // ─────────────────────────────────────────────────────────────────
        // Initial prices (no previous price, so change = 0%)
        // ─────────────────────────────────────────────────────────────────
        System.out.println("\n── Market Open ──");
        market.setStockPrice("AAPL", 175.00);
        market.setStockPrice("GOOGL", 140.00);
        market.setStockPrice("TSLA", 220.00);

        // ─────────────────────────────────────────────────────────────────
        // Price movements — all observers notified automatically
        // ─────────────────────────────────────────────────────────────────
        System.out.println("\n── Mid-morning trading ──");
        market.setStockPrice("AAPL", 178.50); // +2% — bob gets alert, alice doesn't
        market.setStockPrice("TSLA", 205.00); // -6.8% — both alice and bob get alerts

        System.out.println("\n── Afternoon session ──");
        market.setStockPrice("GOOGL", 145.00); // +3.6% — bob gets alert

        // ─────────────────────────────────────────────────────────────────
        // Unsubscribe lobby screen (e.g., building closes at 5pm)
        // ─────────────────────────────────────────────────────────────────
        System.out.println("\n── Lobby closed — unsubscribing lobby screen ──");
        market.removeObserver(lobbyScreen);

        System.out.println("\n── After-hours trading ──");
        market.setStockPrice("AAPL", 182.00); // lobby screen doesn't update

        System.out.println("\n── End of day ──");
        System.out.println("Total audit log entries: " + auditLogger.getLogCount());
    }
}
