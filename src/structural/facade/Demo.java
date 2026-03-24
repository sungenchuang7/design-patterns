package structural.facade;

/**
 * FACADE PATTERN — Demo
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         FACADE PATTERN DEMO          ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // Wire up the subsystem components
        Amplifier amp = new Amplifier();
        StreamingPlayer player = new StreamingPlayer();
        Projector projector = new Projector();
        SmartLights lights = new SmartLights();

        // Create the facade — client uses only this
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(amp, player, projector, lights);

        // ─────────────────────────────────────────────────────────────────
        // One call to watch a movie. Facade coordinates all 9+ subsystem steps.
        // ─────────────────────────────────────────────────────────────────
        homeTheater.watchMovie("Interstellar (2014)");

        // ─────────────────────────────────────────────────────────────────
        // End movie — also one call
        // ─────────────────────────────────────────────────────────────────
        homeTheater.endMovie();

        // ─────────────────────────────────────────────────────────────────
        // Music mode
        // ─────────────────────────────────────────────────────────────────
        homeTheater.listenToMusic("The Dark Side of the Moon — Pink Floyd");

        // ─────────────────────────────────────────────────────────────────
        // You can STILL access subsystem components directly when needed
        // (facade doesn't lock you out — it just provides a simpler path)
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Direct subsystem access (always available) ──");
        amp.setVolume(3); // turn it down a notch
        lights.dim(30); // custom brightness
    }
}
