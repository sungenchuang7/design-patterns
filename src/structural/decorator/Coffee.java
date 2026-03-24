package structural.decorator;

/**
 * COMPONENT INTERFACE — Coffee
 *
 * Both the base coffee and all decorators implement this interface.
 * This is the key to the Decorator pattern: decorators are
 * interchangeable with the component they wrap.
 *
 * UML:
 *
 * «interface»
 * Coffee
 * ──────────────
 * + getCost(): double
 * + getDescription(): String
 * △
 * ├── SimpleCoffee (concrete component)
 * └── CoffeeDecorator (abstract decorator)
 * ├── MilkDecorator
 * ├── SugarDecorator
 * ├── VanillaDecorator
 * └── WhipDecorator
 *
 * You can stack decorators in any order:
 * new WhipDecorator(new VanillaDecorator(new MilkDecorator(new
 * SimpleCoffee())))
 * → Whipped Vanilla Latte
 */
public interface Coffee {
    double getCost();

    String getDescription();
}
