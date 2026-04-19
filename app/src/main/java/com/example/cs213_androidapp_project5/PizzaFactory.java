package com.example.cs213_androidapp_project5;

/**
 * PizzaFactory interface based on the Abstract Factory design pattern.
 * @author wnguy
 */
public interface PizzaFactory {
    Pizza createDeluxe();
    Pizza createMeatzza();
    Pizza createBBQChicken();
    Pizza createBuildYourOwn();
}
