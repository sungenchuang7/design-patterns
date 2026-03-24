package structural.proxy;

/**
 * PROXY PATTERN — Demo
 *
 * Demonstrates virtual proxy (lazy loading) and caching.
 * A photo gallery creates proxy objects for all images immediately,
 * but only loads from disk when an image is actually displayed.
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║          PROXY PATTERN DEMO          ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────
        // Gallery startup: create 3 proxy objects instantly — no loading yet
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Gallery startup: creating image references ──");
        Image img1 = new ProxyImage("vacation_photo_4K.jpg");
        Image img2 = new ProxyImage("family_portrait_8K.png");
        Image img3 = new ProxyImage("landscape_HDR.tiff");
        System.out.println("All 3 proxy objects created instantly (no disk I/O yet)\n");

        // ─────────────────────────────────────────────────────────────────
        // User navigates to image 1 — first display() triggers real load
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── User views image 1 for the first time ──");
        long start = System.currentTimeMillis();
        img1.display();
        System.out.printf("Time: %d ms%n%n", System.currentTimeMillis() - start);

        // ─────────────────────────────────────────────────────────────────
        // User views image 1 again — served from cache, no disk I/O
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── User views image 1 again (should be instant) ──");
        start = System.currentTimeMillis();
        img1.display();
        System.out.printf("Time: %d ms%n%n", System.currentTimeMillis() - start);

        // ─────────────────────────────────────────────────────────────────
        // img2 and img3 were never displayed — still not loaded
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Check which images are loaded ──");
        System.out.println("img1 loaded: " + ((ProxyImage) img1).isLoaded()); // true
        System.out.println("img2 loaded: " + ((ProxyImage) img2).isLoaded()); // false
        System.out.println("img3 loaded: " + ((ProxyImage) img3).isLoaded()); // false
        System.out.println();

        // Can still query filename without loading
        System.out.println("img2 filename: " + img2.getFilename() + " (no load triggered)");
    }
}
