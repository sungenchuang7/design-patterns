package creational.singleton;

/**
 * THREAD-SAFE SINGLETON with Double-Checked Locking
 *
 * Creates the instance only when first requested (lazy initialization),
 * and uses double-checked locking to avoid locking on every call.
 *
 * ✅ Thread-safe
 * ✅ Lazy (created on first use)
 * ✅ High performance (locking only on first creation)
 *
 * The "volatile" keyword is CRITICAL here — it prevents the CPU from
 * reordering instructions, which could cause another thread to see a
 * partially-constructed object.
 *
 * Why double-checked?
 * - First check (without lock): fast path — if already created, return
 * immediately
 * - Second check (inside lock): safety net — another thread might have created
 * it between our first check and acquiring the lock
 */
public class ThreadSafeSingleton {

    // volatile = changes to this variable are immediately visible to all threads
    // and the JVM will not reorder reads/writes around it
    private static volatile ThreadSafeSingleton instance;

    private String configFilePath;
    private java.util.Map<String, String> settings;

    private ThreadSafeSingleton() {
        this.configFilePath = "/etc/app/config.properties";
        this.settings = new java.util.HashMap<>();
        // Simulate loading config from disk
        settings.put("db.host", "localhost");
        settings.put("db.port", "5432");
        settings.put("app.timeout", "30");
        System.out.println("[ThreadSafeSingleton] Config loaded from: " + configFilePath);
    }

    public static ThreadSafeSingleton getInstance() {
        // First check — no synchronization needed if already created
        if (instance == null) {
            // Synchronize only if we might need to create the instance
            synchronized (ThreadSafeSingleton.class) {
                // Second check — another thread might have created it while we waited
                if (instance == null) {
                    instance = new ThreadSafeSingleton();
                }
            }
        }
        return instance;
    }

    public String get(String key) {
        return settings.getOrDefault(key, "NOT_FOUND");
    }

    public void set(String key, String value) {
        settings.put(key, value);
    }

    public void printAll() {
        System.out.println("--- Configuration ---");
        settings.forEach((k, v) -> System.out.println("  " + k + " = " + v));
    }
}
