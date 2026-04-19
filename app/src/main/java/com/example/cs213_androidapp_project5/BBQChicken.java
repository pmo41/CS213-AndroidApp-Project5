package com.example.cs213_androidapp_project5;

/**
 * Class representing a BBQ Chicken pizza.
 * Implements the price calculation and sets initial toppings.
 * @author wnguy
 */
public class BBQChicken extends Pizza {

    /**
     * Default constructor for BBQ Chicken pizza.
     * Sets the default toppings for a BBQ Chicken pizza.
     */
    public BBQChicken() {
        super();
        this.addTopping(Topping.BBQ_CHICKEN);
        this.addTopping(Topping.GREEN_PEPPER);
        this.addTopping(Topping.PROVOLONE);
        this.addTopping(Topping.CHEDDAR);
    }

    /**
     * Calculates the price of the BBQ Chicken pizza based on size.
     * @return the price of the pizza.
     */
    @Override
    public double price() {
        if (this.getSize() == null) return 0.0;
        switch (this.getSize()) {
            case SMALL:
                return 16.99;
            case MEDIUM:
                return 18.99;
            case LARGE:
                return 20.99;
            default:
                return 0.0;
        }
    }
}
