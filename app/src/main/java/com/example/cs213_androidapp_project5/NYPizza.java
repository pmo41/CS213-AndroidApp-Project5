package com.example.cs213_androidapp_project5;

/**
 * Concrete factory for New York-style pizzas.
 * Sets the appropriate crust for each pizza type.
 * @author wnguy
 */
public class NYPizza implements PizzaFactory {

    /**
     * Creates a NY-style Deluxe pizza with Brooklyn crust.
     * @return a Deluxe pizza object.
     */
    @Override
    public Pizza createDeluxe() {
        Pizza pizza = new Deluxe();
        pizza.setCrust(Crust.BROOKLYN);
        return pizza;
    }

    /**
     * Creates a NY-style Meatzza pizza with Hand-tossed crust.
     * @return a Meatzza pizza object.
     */
    @Override
    public Pizza createMeatzza() {
        Pizza pizza = new Meatzza();
        pizza.setCrust(Crust.HAND_TOSSED);
        return pizza;
    }

    /**
     * Creates a NY-style BBQ Chicken pizza with Thin crust.
     * @return a BBQ Chicken pizza object.
     */
    @Override
    public Pizza createBBQChicken() {
        Pizza pizza = new BBQChicken();
        pizza.setCrust(Crust.THIN);
        return pizza;
    }

    /**
     * Creates a NY-style Build Your Own pizza with Hand-tossed crust.
     * @return a BuildYourOwn pizza object.
     */
    @Override
    public Pizza createBuildYourOwn() {
        Pizza pizza = new BuildYourOwn();
        pizza.setCrust(Crust.HAND_TOSSED);
        return pizza;
    }
}
