package creational.singleton;

/**
 * EAGER SINGLETON
 *
 * The instance is created when the class is loaded by the JVM —
 * before anyone calls getInstance(). This is the simplest approach.
 *
 * ✅ Thread-safe: The JVM guarantees class initialization happens once
 * ❌ Not lazy: Instance is created even if never used
 *
 * Use this when the object is lightweight or always needed.
 */
public class EagerSingleton {

    // Created immediately when the class loads. Final = can never be reassigned.
    private static final EagerSingleton INSTANCE = new EagerSingleton();

    private String logLevel;
    private int messageCount;

    // Private constructor: no one outside this class can call "new
    // EagerSingleton()"
    private EagerSingleton() {
        this.logLevel = "INFO";
        this.messageCount = 0;
        System.out.println("[EagerSingleton] Logger instance created.");
    }

    // The one and only way to get the instance
    public static EagerSingleton getInstance() {
        return INSTANCE;
    }

    public void log(String level, String message) {
        messageCount++;
        System.out.printf("[%s] #%d %s%n", level, messageCount, message);
    }

    public void setLogLevel(String logLevel) {
        this.logLevel = logLevel;
    }

    public String getLogLevel() {
        return logLevel;
    }

    public int getMessageCount() {
        return messageCount;
    }
}
