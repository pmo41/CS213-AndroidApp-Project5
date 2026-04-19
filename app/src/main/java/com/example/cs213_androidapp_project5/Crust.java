package com.example.cs213_androidapp_project5;

/**
 * Enum class for Pizza crusts.
 * @author wnguy
 */
public enum Crust {
    DEEP_DISH,
    PAN,
    STUFFED,
    BROOKLYN,
    THIN,
    HAND_TOSSED;

    @Override
    public String toString() {
        String name = name().toLowerCase().replace('_', ' ');
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }
}
