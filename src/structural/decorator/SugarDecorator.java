package structural.decorator;

/** Adds sugar: +$0.10 */
public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.10;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Sugar";
    }
}
