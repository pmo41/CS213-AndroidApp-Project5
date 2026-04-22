package com.example.cs213_androidapp_project5;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit test class for the price() method in BuildYourOwn class.
 * Requirement #9: Minimum of 5 test cases.
 * @author wnguy
 */
public class BuildYourOwnTest {

    private static final double DELTA = 0.001;

    /**
     * Test a Small Build Your Own pizza with 0 toppings.
     * Price should be 10.99.
     */
    @Test
    public void testSmallNoToppings() {
        BuildYourOwn pizza = new BuildYourOwn();
        pizza.setSize(Size.SMALL);
        assertEquals(10.99, pizza.price(), DELTA);
    }

    /**
     * Test a Medium Build Your Own pizza with 3 toppings.
     * Price should be 12.99 + (3 * 1.69) = 18.06.
     */
    @Test
    public void testMediumThreeToppings() {
        BuildYourOwn pizza = new BuildYourOwn();
        pizza.setSize(Size.MEDIUM);
        pizza.getToppings().add(Topping.SAUSAGE);
        pizza.getToppings().add(Topping.PEPPERONI);
        pizza.getToppings().add(Topping.MUSHROOM);
        assertEquals(18.06, pizza.price(), DELTA);
    }

    /**
     * Test a Large Build Your Own pizza with 5 toppings (Max).
     * Price should be 14.99 + (5 * 1.69) = 23.44.
     */
    @Test
    public void testLargeFiveToppings() {
        BuildYourOwn pizza = new BuildYourOwn();
        pizza.setSize(Size.LARGE);
        pizza.getToppings().add(Topping.SAUSAGE);
        pizza.getToppings().add(Topping.PEPPERONI);
        pizza.getToppings().add(Topping.MUSHROOM);
        pizza.getToppings().add(Topping.ONION);
        pizza.getToppings().add(Topping.BLACK_OLIVE);
        assertEquals(23.44, pizza.price(), DELTA);
    }

    /**
     * Test a Small Build Your Own pizza with 1 topping.
     * Price should be 10.99 + 1.69 = 12.68.
     */
    @Test
    public void testSmallOneTopping() {
        BuildYourOwn pizza = new BuildYourOwn();
        pizza.setSize(Size.SMALL);
        pizza.getToppings().add(Topping.GREEN_PEPPER);
        assertEquals(12.68, pizza.price(), DELTA);
    }

    /**
     * Test a Large Build Your Own pizza with 0 toppings.
     * Price should be 14.99.
     */
    @Test
    public void testLargeNoToppings() {
        BuildYourOwn pizza = new BuildYourOwn();
        pizza.setSize(Size.LARGE);
        assertEquals(14.99, pizza.price(), DELTA);
    }
}
