package model;

import java.util.HashMap;
import java.util.Map;

/**
 * Author: Maheshwar Prasad
 */
public class CoffeeRecipe {
    private final Map<Ingredient, Integer> ingredients;

    private CoffeeRecipe(Builder builder) {
        this.ingredients = builder.ingredients;
    }

    public Map<Ingredient, Integer> getIngredients() {
        return ingredients;
    }

    public static class Builder {

        private final Map<Ingredient, Integer> ingredients = new HashMap<>();

        public Builder addIngredient(Ingredient ingredient, int qty) {
            ingredients.put(ingredient, qty);
            return this;
        }

        public CoffeeRecipe build() {
            return new CoffeeRecipe(this);
        }
    }
}