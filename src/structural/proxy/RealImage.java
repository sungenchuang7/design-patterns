package structural.proxy;

/**
 * REAL SUBJECT — RealImage
 *
 * Loading a high-resolution image from disk is expensive.
 * We want to defer this until the image is actually displayed.
 */
public class RealImage implements Image {

    private final String filename;
    private byte[] imageData; // simulates loaded image data

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk(); // expensive operation at construction time
    }

    private void loadFromDisk() {
        System.out.println("  [RealImage] Loading from disk: " + filename + " ...");
        // Simulate slow disk/network I/O
        try {
            Thread.sleep(300);
        } catch (InterruptedException ignored) {
        }
        this.imageData = new byte[1024 * 1024]; // simulate 1MB image
        System.out.println("  [RealImage] Loaded: " + filename + " (" + imageData.length / 1024 + " KB)");
    }

    @Override
    public void display() {
        System.out.println("  [RealImage] Displaying: " + filename);
    }

    @Override
    public String getFilename() {
        return filename;
    }
}
