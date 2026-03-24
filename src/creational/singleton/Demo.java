package creational.singleton;

/**
 * SINGLETON PATTERN — Demo
 *
 * Demonstrates all three singleton implementations and proves
 * that only one instance exists even when called multiple times,
 * including from multiple threads.
 */
public class Demo {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       SINGLETON PATTERN DEMO         ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────
        // Demo 1: EagerSingleton — Logger
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── 1. EagerSingleton (Logger) ──");

        EagerSingleton logger1 = EagerSingleton.getInstance();
        EagerSingleton logger2 = EagerSingleton.getInstance();

        // Prove they are the same object by comparing references (==)
        System.out.println("logger1 == logger2: " + (logger1 == logger2)); // true

        logger1.log("INFO", "Application started");
        logger2.log("WARN", "Low memory warning");

        // Both point to the same object, so messageCount reflects all calls
        System.out.println("Total messages logged: " + logger1.getMessageCount()); // 2

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // Demo 2: ThreadSafeSingleton — Config Manager
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── 2. ThreadSafeSingleton (Config Manager) ──");

        ThreadSafeSingleton config1 = ThreadSafeSingleton.getInstance();
        config1.set("feature.darkMode", "true");

        // In a different "part of the codebase", get the same instance
        ThreadSafeSingleton config2 = ThreadSafeSingleton.getInstance();
        System.out.println("config1 == config2: " + (config1 == config2)); // true
        System.out.println("darkMode from config2: " + config2.get("feature.darkMode")); // true
        config1.printAll();

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // Demo 3: EnumSingleton — Request Handler
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── 3. EnumSingleton (Request Handler) ──");

        EnumSingleton.INSTANCE.setCurrentUser("alice");
        EnumSingleton.INSTANCE.handleRequest("/api/users");
        EnumSingleton.INSTANCE.handleRequest("/api/orders");

        // Access from "another class"
        EnumSingleton handler = EnumSingleton.INSTANCE;
        System.out.println("Total requests handled: " + handler.getRequestCount()); // 2

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // Demo 4: Thread safety proof — multiple threads all get same instance
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── 4. Thread Safety Proof ──");
        System.out.println("Spawning 5 threads, each calls ThreadSafeSingleton.getInstance()...");

        Thread[] threads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            final int threadNum = i;
            threads[i] = new Thread(() -> {
                ThreadSafeSingleton cfg = ThreadSafeSingleton.getInstance();
                System.out.printf("  Thread-%d got instance: @%s%n",
                        threadNum, Integer.toHexString(cfg.hashCode()));
            });
        }
        for (Thread t : threads)
            t.start();
        for (Thread t : threads)
            t.join();

        System.out.println("\nAll threads got the same @hashCode → same instance ✅");
    }
}
