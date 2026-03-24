package structural.facade;

/** Subsystem component: the smart lights */
public class SmartLights {
    private int brightness = 100;

    public void on() {
        brightness = 100;
        System.out.println("  [Lights] ON (100%)");
    }

    public void off() {
        brightness = 0;
        System.out.println("  [Lights] OFF");
    }

    public void dim(int percent) {
        brightness = percent;
        System.out.println("  [Lights] Dimmed to " + percent + "%");
    }

    public void setMovieScene() {
        System.out.println("  [Lights] Scene: MOVIE (warm, 10%)");
        brightness = 10;
    }
}
