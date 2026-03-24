package creational.singleton;

/**
 * ENUM SINGLETON — The Best Java Singleton
 *
 * Joshua Bloch (Effective Java) recommends this as the best way to implement
 * a singleton in Java. The JVM guarantees that enum values are instantiated
 * exactly once, even in multi-threaded programs.
 *
 * ✅ Thread-safe (JVM guarantee)
 * ✅ Reflection-proof (can't use Constructor.setAccessible to bypass it)
 * ✅ Serialization-safe (enums are serialized by name, not by instance)
 * ✅ Almost zero boilerplate
 * ❌ Not lazy (created at class load, like EagerSingleton)
 * ❌ Can't extend a superclass (enums can't extend classes, only interfaces)
 */
public enum EnumSingleton {

    INSTANCE; // This IS the singleton. The JVM creates exactly one.

    // State lives inside the enum
    private int requestCount = 0;
    private String currentUser = "anonymous";

    // Methods work just like a regular class
    public void handleRequest(String endpoint) {
        requestCount++;
        System.out.printf("[EnumSingleton] Request #%d to %s by %s%n",
                requestCount, endpoint, currentUser);
    }

    public void setCurrentUser(String user) {
        this.currentUser = user;
    }

    public int getRequestCount() {
        return requestCount;
    }
}
