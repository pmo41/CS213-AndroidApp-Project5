package com.example.cs213_androidapp_project5;

/**
 * Class representing a Meatzza pizza.
 * Implements the price calculation and sets initial toppings.
 * @author wnguy
 */
public class Meatzza extends Pizza {

    /**
     * Default constructor for Meatzza pizza.
     * Sets the default toppings for a Meatzza pizza.
     */
    public Meatzza() {
        super();
        this.addTopping(Topping.SAUSAGE);
        this.addTopping(Topping.PEPPERONI);
        this.addTopping(Topping.BEEF);
        this.addTopping(Topping.HAM);
    }

    /**
     * Calculates the price of the Meatzza pizza based on size.
     * @return the price of the pizza.
     */
    @Override
    public double price() {
        if (this.getSize() == null) return 0.0;
        switch (this.getSize()) {
            case SMALL:
                return 19.99;
            case MEDIUM:
                return 21.99;
            case LARGE:
                return 23.99;
            default:
                return 0.0;
        }
    }
}
