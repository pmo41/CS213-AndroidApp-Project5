package com.example.cs213_androidapp_project5;

/**
 * Class representing a Deluxe pizza.
 * Implements the price calculation and sets initial toppings.
 * @author wnguy
 */
public class Deluxe extends Pizza {

    /**
     * Default constructor for Deluxe pizza.
     * Sets the default toppings for a Deluxe pizza.
     */
    public Deluxe() {
        super();
        this.addTopping(Topping.SAUSAGE);
        this.addTopping(Topping.PEPPERONI);
        this.addTopping(Topping.GREEN_PEPPER);
        this.addTopping(Topping.ONION);
        this.addTopping(Topping.MUSHROOM);
    }

    /**
     * Calculates the price of the Deluxe pizza based on size.
     * @return the price of the pizza.
     */
    @Override
    public double price() {
        if (this.getSize() == null) return 0.0;
        switch (this.getSize()) {
            case SMALL:
                return 18.99;
            case MEDIUM:
                return 20.99;
            case LARGE:
                return 22.99;
            default:
                return 0.0;
        }
    }
}
