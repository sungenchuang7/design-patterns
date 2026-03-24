package structural.facade;

/** Subsystem component: the streaming player */
public class StreamingPlayer {
    private String currentTitle;

    public void turnOn() {
        System.out.println("  [Player] Power ON");
    }

    public void turnOff() {
        System.out.println("  [Player] Power OFF");
    }

    public void play(String title) {
        currentTitle = title;
        System.out.println("  [Player] ▶ Playing: " + title);
    }

    public void pause() {
        System.out.println("  [Player] ⏸ Paused: " + currentTitle);
    }

    public void stop() {
        currentTitle = null;
        System.out.println("  [Player] ⏹ Stopped");
    }

    public void setHDMIOutput(int port) {
        System.out.println("  [Player] HDMI output → port " + port);
    }
}
