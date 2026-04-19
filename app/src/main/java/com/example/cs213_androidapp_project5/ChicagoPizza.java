package com.example.cs213_androidapp_project5;

/**
 * Concrete factory for Chicago-style pizzas.
 * Sets the appropriate crust for each pizza type.
 * @author wnguy
 */
public class ChicagoPizza implements PizzaFactory {

    /**
     * Creates a Chicago-style Deluxe pizza with Deep Dish crust.
     * @return a Deluxe pizza object.
     */
    @Override
    public Pizza createDeluxe() {
        Pizza pizza = new Deluxe();
        pizza.setCrust(Crust.DEEP_DISH);
        return pizza;
    }

    /**
     * Creates a Chicago-style Meatzza pizza with Stuffed crust.
     * @return a Meatzza pizza object.
     */
    @Override
    public Pizza createMeatzza() {
        Pizza pizza = new Meatzza();
        pizza.setCrust(Crust.STUFFED);
        return pizza;
    }

    /**
     * Creates a Chicago-style BBQ Chicken pizza with Pan crust.
     * @return a BBQ Chicken pizza object.
     */
    @Override
    public Pizza createBBQChicken() {
        Pizza pizza = new BBQChicken();
        pizza.setCrust(Crust.PAN);
        return pizza;
    }

    /**
     * Creates a Chicago-style Build Your Own pizza with Pan crust.
     * @return a BuildYourOwn pizza object.
     */
    @Override
    public Pizza createBuildYourOwn() {
        Pizza pizza = new BuildYourOwn();
        pizza.setCrust(Crust.PAN);
        return pizza;
    }
}
