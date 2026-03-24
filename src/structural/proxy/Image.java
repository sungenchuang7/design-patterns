package structural.proxy;

/**
 * SUBJECT INTERFACE — Image
 *
 * Both RealImage and ProxyImage implement this.
 * Client code uses only this interface — it doesn't know if it has
 * a real image or a proxy.
 *
 * There are several types of Proxy:
 * - Virtual Proxy: defers expensive object creation until needed (shown here)
 * - Protection Proxy: controls access based on permissions
 * - Remote Proxy: represents an object in a different process/machine (RMI)
 * - Caching Proxy: caches results of expensive operations
 * - Logging Proxy: adds logging around the real object (shown in ProxyImage)
 */
public interface Image {
    void display();

    String getFilename();
}
