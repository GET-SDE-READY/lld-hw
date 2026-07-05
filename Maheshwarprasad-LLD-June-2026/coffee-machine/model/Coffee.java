package model;

/**
 * Author: Maheshwar Prasad
 */
public class Coffee {
    private final String name;
    private final double price;
    private final CoffeeRecipe recipe;

    public Coffee(String name, double price, CoffeeRecipe recipe) {
        this.name = name;
        this.price = price;
        this.recipe = recipe;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public CoffeeRecipe getRecipe() {
        return recipe;
    }
}
