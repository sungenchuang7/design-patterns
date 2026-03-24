package creational.abstractfactory;

/**
 * ABSTRACT PRODUCT A: Button
 *
 * Every UI factory produces a Button. What kind depends on the factory.
 * Client code only ever interacts with this interface.
 */
public interface Button {
    void render();

    void onClick();
}
