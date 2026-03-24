package structural.proxy;

/**
 * PROXY — ProxyImage (Virtual Proxy + Caching Proxy + Logging Proxy)
 *
 * The proxy sits between the client and RealImage.
 * It defers creating RealImage until display() is first called (lazy loading),
 * then caches it so subsequent display() calls don't reload from disk.
 *
 * Notice: ProxyImage implements Image, so the client can't tell the difference.
 *
 * UML:
 *
 * Client ──calls──► Image (interface)
 * △
 * ├── RealImage (the real thing)
 * └── ProxyImage (proxy)
 * │ creates lazily
 * └──────────► RealImage
 */
public class ProxyImage implements Image {

    private final String filename;
    private RealImage realImage; // null until first display() call

    private int displayCount = 0;

    public ProxyImage(String filename) {
        this.filename = filename;
        // Note: we do NOT load the image here — that's the whole point!
        System.out.println("  [ProxyImage] Proxy created for: " + filename + " (image NOT loaded yet)");
    }

    @Override
    public void display() {
        // Lazy initialization: create the real image only when needed
        if (realImage == null) {
            System.out.println("  [ProxyImage] First access — creating RealImage...");
            realImage = new RealImage(filename); // expensive, happens only once
        } else {
            System.out.println("  [ProxyImage] Cache hit — reusing loaded image.");
        }

        // Logging: always log before delegating
        displayCount++;
        System.out.println("  [ProxyImage] Display #" + displayCount + " for: " + filename);

        // Delegate to the real object
        realImage.display();
    }

    @Override
    public String getFilename() {
        return filename; // can answer this without loading the image
    }

    public int getDisplayCount() {
        return displayCount;
    }

    public boolean isLoaded() {
        return realImage != null;
    }
}
