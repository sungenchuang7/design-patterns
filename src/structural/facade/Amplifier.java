package structural.facade;

/** Subsystem component: the amplifier */
public class Amplifier {
    private int volume = 0;
    private boolean on = false;

    public void turnOn() {
        on = true;
        System.out.println("  [Amp] Power ON");
    }

    public void turnOff() {
        on = false;
        System.out.println("  [Amp] Power OFF");
    }

    public void setVolume(int vol) {
        volume = vol;
        System.out.println("  [Amp] Volume → " + vol);
    }

    public void setSurroundSound() {
        System.out.println("  [Amp] Surround sound: ENABLED (Dolby Atmos)");
    }

    public void setStereoSound() {
        System.out.println("  [Amp] Surround sound: OFF (stereo)");
    }
}
