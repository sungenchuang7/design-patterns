package structural.facade;

/** Subsystem component: the projector */
public class Projector {
    public void turnOn() {
        System.out.println("  [Projector] Power ON (warming up lamp)");
    }

    public void turnOff() {
        System.out.println("  [Projector] Power OFF (lamp cooling)");
    }

    public void setInput(String src) {
        System.out.println("  [Projector] Input source → " + src);
    }

    public void setWideScreenMode() {
        System.out.println("  [Projector] Aspect ratio → 16:9 widescreen");
    }
}
