package structural.decorator;

/**
 * CONCRETE COMPONENT: A plain espresso shot — the base object being decorated.
 */
public class SimpleCoffee implements Coffee {
    @Override
    public double getCost() {
        return 1.50;
    }

    @Override
    public String getDescription() {
        return "Espresso";
    }
}
