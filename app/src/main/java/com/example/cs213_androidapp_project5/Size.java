package com.example.cs213_androidapp_project5;

/**
 * Enum class for Pizza sizes.
 * @author wnguy
 */
public enum Size {
    SMALL,
    MEDIUM,
    LARGE;

    @Override
    public String toString() {
        return name().substring(0, 1).toUpperCase() + name().substring(1).toLowerCase();
    }
}
