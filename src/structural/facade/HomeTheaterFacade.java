package structural.facade;

/**
 * FACADE — HomeTheaterFacade
 *
 * Provides a simple, high-level interface to the complex home theater
 * subsystem (Amplifier + StreamingPlayer + Projector + SmartLights).
 *
 * BEFORE the Facade, watching a movie requires:
 * lights.dim(10); lights.setMovieScene();
 * projector.turnOn(); projector.setInput("HDMI-1");
 * projector.setWideScreenMode();
 * amp.turnOn(); amp.setVolume(5); amp.setSurroundSound();
 * player.turnOn(); player.setHDMIOutput(1); player.play(movie);
 * (that's 9+ method calls, easy to get wrong or forget a step)
 *
 * AFTER the Facade, watching a movie is just:
 * homeTheater.watchMovie("Inception");
 *
 * The Facade doesn't replace the subsystem — you can still access
 * components directly for fine-grained control. The facade is an
 * additional convenience layer, not a replacement.
 */
public class HomeTheaterFacade {

    // The facade holds references to every subsystem component
    private final Amplifier amp;
    private final StreamingPlayer player;
    private final Projector projector;
    private final SmartLights lights;

    public HomeTheaterFacade(Amplifier amp, StreamingPlayer player,
            Projector projector, SmartLights lights) {
        this.amp = amp;
        this.player = player;
        this.projector = projector;
        this.lights = lights;
    }

    /**
     * One method to start movie night. Coordinates 9+ subsystem operations
     * in the right order, so the client never has to think about it.
     */
    public void watchMovie(String title) {
        System.out.println(">> Getting ready to watch: " + title);
        lights.setMovieScene();
        projector.turnOn();
        projector.setInput("HDMI-1");
        projector.setWideScreenMode();
        amp.turnOn();
        amp.setVolume(7);
        amp.setSurroundSound();
        player.turnOn();
        player.setHDMIOutput(1);
        player.play(title);
        System.out.println(">> Enjoy the movie! 🎬\n");
    }

    /**
     * One method to end movie night in a safe, ordered sequence.
     */
    public void endMovie() {
        System.out.println(">> Shutting down home theater...");
        player.stop();
        player.turnOff();
        amp.turnOff();
        projector.turnOff();
        lights.on();
        System.out.println(">> Good night! 💡\n");
    }

    /**
     * Quick music listening mode — lower complexity than movie mode.
     */
    public void listenToMusic(String album) {
        System.out.println(">> Starting music: " + album);
        lights.dim(50);
        amp.turnOn();
        amp.setVolume(4);
        amp.setStereoSound();
        player.turnOn();
        player.play(album);
        System.out.println(">> Music playing. 🎵\n");
    }
}
