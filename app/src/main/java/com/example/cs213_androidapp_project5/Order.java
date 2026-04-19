package com.example.cs213_androidapp_project5;

import java.util.ArrayList;

/**
 * Class representing a pizza order.
 * Each order has a unique number and a list of pizzas.
 * @author wnguy
 */
public class Order {
    private int number;
    private ArrayList<Pizza> pizzas;
    private static int nextOrderNumber = 1;

    /**
     * Constructor for Order.
     * Automatically assigns a unique order number.
     */
    public Order() {
        this.number = nextOrderNumber++;
        this.pizzas = new ArrayList<>();
    }

    /**
     * Gets the order number.
     * @return the order number.
     */
    public int getNumber() {
        return number;
    }

    /**
     * Gets the list of pizzas in the order.
     * @return ArrayList of pizzas.
     */
    public ArrayList<Pizza> getPizzas() {
        return pizzas;
    }

    /**
     * Adds a pizza to the order.
     * @param pizza the Pizza to add.
     */
    public void addPizza(Pizza pizza) {
        pizzas.add(pizza);
    }

    /**
     * Removes a pizza from the order.
     * @param pizza the Pizza to remove.
     */
    public void removePizza(Pizza pizza) {
        pizzas.remove(pizza);
    }

    private static final double NJ_TAX_RATE = 0.06625;

    /**
     * Calculates the subtotal price of all pizzas in the order.
     * @return the subtotal.
     */
    public double calculateSubtotal() {
        double subtotal = 0;
        for (Pizza pizza : pizzas) {
            subtotal += pizza.price();
        }
        return subtotal;
    }

    /**
     * Calculates the sales tax for the order.
     * @return the sales tax amount.
     */
    public double calculateTax() {
        return calculateSubtotal() * NJ_TAX_RATE;
    }

    /**
     * Calculates the total price (subtotal + tax).
     * @return the total price.
     */
    public double calculateTotal() {
        return calculateSubtotal() + calculateTax();
    }
}
