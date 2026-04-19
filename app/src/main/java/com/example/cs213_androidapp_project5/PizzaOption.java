package com.example.cs213_androidapp_project5;

/**
 * Class representing a pizza option for the RecyclerView.
 * Stores the style, type, and image resource ID.
 * @author wnguy
 */
public class PizzaOption {
    private String style;
    private String type;
    private int imageResourceId;

    /**
     * Constructor for PizzaOption.
     * @param style The style (Chicago or NY).
     * @param type The type (Deluxe, BBQ Chicken, etc.).
     * @param imageResourceId The resource ID of the image.
     */
    public PizzaOption(String style, String type, int imageResourceId) {
        this.style = style;
        this.type = type;
        this.imageResourceId = imageResourceId;
    }

    /**
     * Gets the style of the pizza.
     * @return style string.
     */
    public String getStyle() {
        return style;
    }

    /**
     * Gets the type of the pizza.
     * @return type string.
     */
    public String getType() {
        return type;
    }

    /**
     * Gets the image resource ID.
     * @return resource ID.
     */
    public int getImageResourceId() {
        return imageResourceId;
    }

    /**
     * Returns a string representation of the pizza option.
     * @return formatted string.
     */
    @Override
    public String toString() {
        return style + " Style " + type;
    }
}
