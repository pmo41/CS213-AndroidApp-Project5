package com.example.cs213_androidapp_project5;

import java.util.ArrayList;

/**
 * Singleton class to share data between activities.
 * Manages the current order and the list of all store orders.
 * @author wnguy
 */
public class DataHolder {
    private static DataHolder instance;
    private Order currentOrder;
    private ArrayList<Order> storeOrders;

    /**
     * Private constructor for Singleton.
     */
    private DataHolder() {
        currentOrder = new Order();
        storeOrders = new ArrayList<>();
    }

    /**
     * Gets the single instance of DataHolder.
     * @return the instance.
     */
    public static synchronized DataHolder getInstance() {
        if (instance == null) {
            instance = new DataHolder();
        }
        return instance;
    }

    /**
     * Gets the current order.
     * @return the current order.
     */
    public Order getCurrentOrder() {
        return currentOrder;
    }

    /**
     * Resets the current order by creating a new Order object.
     */
    public void resetCurrentOrder() {
        currentOrder = new Order();
    }

    /**
     * Adds the current order to store orders.
     */
    public void placeOrder() {
        storeOrders.add(currentOrder);
        resetCurrentOrder();
    }

    /**
     * Gets the list of all store orders.
     * @return ArrayList of orders.
     */
    public ArrayList<Order> getStoreOrders() {
        return storeOrders;
    }
}
