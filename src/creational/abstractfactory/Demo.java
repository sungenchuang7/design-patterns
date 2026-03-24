package creational.abstractfactory;

/**
 * ABSTRACT FACTORY PATTERN — Demo
 *
 * Scenario: Cross-platform desktop application. At startup, detect
 * the OS and select the appropriate UI factory. All subsequent UI
 * component creation goes through the factory — ensuring consistent
 * look and feel without any OS-specific code in the client.
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║    ABSTRACT FACTORY PATTERN DEMO         ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────
        // Detect OS at startup → choose the factory
        // This is the ONLY place where OS-specific code exists.
        // ─────────────────────────────────────────────────────────────────
        String os = System.getProperty("os.name").toLowerCase();
        UIFactory factory;

        if (os.contains("mac")) {
            System.out.println("Detected: macOS → Using MacFactory");
            factory = new MacFactory();
        } else if (os.contains("win")) {
            System.out.println("Detected: Windows → Using WindowsFactory");
            factory = new WindowsFactory();
        } else {
            System.out.println("Detected: " + os + " → Defaulting to MacFactory for demo");
            factory = new MacFactory();
        }

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // Application code: uses only UIFactory, Button, Checkbox interfaces.
        // It doesn't know (or care) if it's Windows or Mac underneath.
        // ─────────────────────────────────────────────────────────────────
        renderLoginScreen(factory);

        System.out.println();
        System.out.println("── Force Windows Factory (to show contrast) ──");
        renderLoginScreen(new WindowsFactory());

        System.out.println();
        System.out.println("── Force Mac Factory ──");
        renderLoginScreen(new MacFactory());
    }

    /**
     * Renders a login screen using whatever factory it's given.
     * This method has ZERO platform-specific code.
     * Swap the factory → entire look changes automatically.
     */
    private static void renderLoginScreen(UIFactory factory) {
        System.out.println("Rendering login screen with: " + factory.getClass().getSimpleName());

        Button loginButton = factory.createButton();
        Button cancelButton = factory.createButton();
        Checkbox rememberMe = factory.createCheckbox();

        System.out.println("  Login button:");
        loginButton.render();

        System.out.println("  Cancel button:");
        cancelButton.render();

        System.out.println("  'Remember Me' checkbox:");
        rememberMe.render();

        System.out.println("  User clicks 'Remember Me':");
        rememberMe.toggle();

        System.out.println("  User clicks 'Login':");
        loginButton.onClick();
    }
}
