package com.example.cs213_androidapp_project5;

/**
 * Class representing a Build Your Own pizza.
 * Allows customization of toppings and calculates price accordingly.
 * @author wnguy
 */
public class BuildYourOwn extends Pizza {
    private static final double BASE_SMALL = 10.99;
    private static final double BASE_MEDIUM = 12.99;
    private static final double BASE_LARGE = 14.99;
    private static final double TOPPING_PRICE = 1.69;

    /**
     * Default constructor for BuildYourOwn pizza.
     */
    public BuildYourOwn() {
        super();
    }

    /**
     * Calculates the price of the Build Your Own pizza.
     * Base price depends on size, plus 1.69 per topping.
     * @return the price of the pizza.
     */
    @Override
    public double price() {
        if (this.getSize() == null) return 0.0;
        double price = 0.0;
        switch (this.getSize()) {
            case SMALL:
                price = BASE_SMALL;
                break;
            case MEDIUM:
                price = BASE_MEDIUM;
                break;
            case LARGE:
                price = BASE_LARGE;
                break;
        }
        price += this.getToppings().size() * TOPPING_PRICE;
        return price;
    }
}
