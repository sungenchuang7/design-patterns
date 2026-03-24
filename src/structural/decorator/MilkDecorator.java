package structural.decorator;

/** Adds milk to the coffee: +$0.25, description gets ", Milk" appended */
public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.25;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Milk";
    }
}
