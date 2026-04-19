package com.example.cs213_androidapp_project5;

import java.util.ArrayList;

/**
 * Abstract class for Pizza.
 * Represents the base for all pizza types in the application.
 * @author wnguy
 */
public abstract class Pizza {
    private ArrayList<Topping> toppings;
    private Crust crust;
    private Size size;

    /**
     * Default constructor for Pizza.
     * Initializes the toppings list.
     */
    public Pizza() {
        this.toppings = new ArrayList<>();
    }

    /**
     * Abstract method to calculate the price of the pizza.
     * @return the price of the pizza as a double.
     */
    public abstract double price();

    /**
     * Gets the list of toppings on the pizza.
     * @return ArrayList of toppings.
     */
    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    /**
     * Gets the crust of the pizza.
     * @return the Crust enum value.
     */
    public Crust getCrust() {
        return crust;
    }

    /**
     * Sets the crust of the pizza.
     * @param crust the Crust enum value.
     */
    public void setCrust(Crust crust) {
        this.crust = crust;
    }

    /**
     * Gets the size of the pizza.
     * @return the Size enum value.
     */
    public Size getSize() {
        return size;
    }

    /**
     * Sets the size of the pizza.
     * @param size the Size enum value.
     */
    public void setSize(Size size) {
        this.size = size;
    }

    /**
     * Adds a topping to the pizza.
     * @param topping the Topping to add.
     */
    public void addTopping(Topping topping) {
        this.toppings.add(topping);
    }

    /**
     * Removes a topping from the pizza.
     * @param topping the Topping to remove.
     */
    public void removeTopping(Topping topping) {
        this.toppings.remove(topping);
    }
}
