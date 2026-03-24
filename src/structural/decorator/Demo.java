package structural.decorator;

/**
 * DECORATOR PATTERN — Demo
 *
 * Stack decorators in any combination to create any drink.
 * No subclass explosion: 4 decorators cover 2^4 = 16 combinations
 * (vs. needing 16 separate Coffee subclasses without the pattern).
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       DECORATOR PATTERN DEMO         ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────
        // Order 1: Plain espresso
        // ─────────────────────────────────────────────────────────────────
        Coffee espresso = new SimpleCoffee();
        printOrder("Plain Espresso", espresso);

        // ─────────────────────────────────────────────────────────────────
        // Order 2: Espresso + Milk
        // ─────────────────────────────────────────────────────────────────
        Coffee latte = new MilkDecorator(new SimpleCoffee());
        printOrder("Latte", latte);

        // ─────────────────────────────────────────────────────────────────
        // Order 3: Espresso + Milk + 2x Sugar
        // ─────────────────────────────────────────────────────────────────
        Coffee sweetLatte = new SugarDecorator(new SugarDecorator(new MilkDecorator(new SimpleCoffee())));
        printOrder("Sweet Latte (double sugar)", sweetLatte);

        // ─────────────────────────────────────────────────────────────────
        // Order 4: The full "Fancy Special"
        // Espresso + Milk + Vanilla + Whip
        // ─────────────────────────────────────────────────────────────────
        Coffee fancySpecial = new WhipDecorator(
                new VanillaDecorator(
                        new MilkDecorator(
                                new SimpleCoffee())));
        printOrder("Vanilla Latte with Whip", fancySpecial);

        // ─────────────────────────────────────────────────────────────────
        // Key insight: decorators wrap decorators — the outer layer
        // doesn't know what's inside, it just calls the interface.
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── How the wrapping works (inside-out) ──");
        System.out.println("WhipDecorator");
        System.out.println("  └─ VanillaDecorator");
        System.out.println("       └─ MilkDecorator");
        System.out.println("            └─ SimpleCoffee");
        System.out.println();
        System.out.println("Cost calculation:");
        System.out.println("  SimpleCoffee:    $1.50");
        System.out.println("  + MilkDecorator: $0.25");
        System.out.println("  + VanillaDecorator: $0.50");
        System.out.println("  + WhipDecorator: $0.75");
        System.out.printf("  = TOTAL: $%.2f%n", fancySpecial.getCost());
    }

    private static void printOrder(String orderName, Coffee coffee) {
        System.out.printf("%-35s  →  $%.2f%n", coffee.getDescription(), coffee.getCost());
    }
}
