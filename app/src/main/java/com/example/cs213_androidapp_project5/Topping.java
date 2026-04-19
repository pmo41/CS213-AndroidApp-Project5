package com.example.cs213_androidapp_project5;

/**
 * Enum class for Pizza toppings.
 * Includes at least 13 toppings as per requirements.
 * @author wnguy
 */
public enum Topping {
    SAUSAGE,
    PEPPERONI,
    GREEN_PEPPER,
    ONION,
    MUSHROOM,
    BBQ_CHICKEN,
    PROVOLONE,
    CHEDDAR,
    BEEF,
    HAM,
    PINEAPPLE,
    BLACK_OLIVE,
    SPINACH;

    @Override
    public String toString() {
        String name = name().toLowerCase().replace('_', ' ');
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }
}
