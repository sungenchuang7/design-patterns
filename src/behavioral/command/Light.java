package behavioral.command;

/**
 * RECEIVER — Light
 * The actual object that does the real work.
 * Commands delegate to the receiver; they don't perform actions themselves.
 */
public class Light {

    private final String location;
    private boolean on = false;
    private int brightness = 100;

    public Light(String location) {
        this.location = location;
    }

    public void turnOn() {
        on = true;
        System.out.println("  [" + location + " Light] ON (brightness: " + brightness + "%)");
    }

    public void turnOff() {
        on = false;
        System.out.println("  [" + location + " Light] OFF");
    }

    public void setBrightness(int level) {
        int previous = this.brightness;
        this.brightness = Math.max(0, Math.min(100, level));
        System.out.println("  [" + location + " Light] Brightness: " + previous + "% → " + brightness + "%");
    }

    public boolean isOn() {
        return on;
    }

    public int getBrightness() {
        return brightness;
    }

    public String getLocation() {
        return location;
    }
}
