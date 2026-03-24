package structural.decorator;

/**
 * ABSTRACT DECORATOR — CoffeeDecorator
 *
 * Holds a reference to a Coffee component (another Coffee — could be
 * a SimpleCoffee or another decorator). Delegates both methods to the
 * wrapped component, so subclass decorators only need to override
 * what they actually change.
 *
 * This is the decorator "backbone" — it implements Coffee so it can
 * be used anywhere Coffee is expected, and it wraps a Coffee so it
 * can delegate to the inner object.
 */
public abstract class CoffeeDecorator implements Coffee {

    // The wrapped component — could be SimpleCoffee OR another decorator
    protected final Coffee wrappedCoffee;

    public CoffeeDecorator(Coffee coffee) {
        this.wrappedCoffee = coffee;
    }

    // Default: delegate to the wrapped component
    @Override
    public double getCost() {
        return wrappedCoffee.getCost();
    }

    @Override
    public String getDescription() {
        return wrappedCoffee.getDescription();
    }
}
