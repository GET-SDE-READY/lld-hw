package coffee;

import inventory.Inventory;
import model.Coffee;

/**
 * Author: Maheshwar Prasad
 */
public abstract class CoffeeMaker {

    public final void prepare(Coffee coffee){

        Inventory inventory=Inventory.getInstance();

        if(!inventory.hasIngredients(coffee.getRecipe().getIngredients()))
            throw new RuntimeException("Insufficient Ingredients");

        boilWater();

        addIngredients();

        brew();

        inventory.consume(coffee.getRecipe().getIngredients());

        serve(coffee);

    }

    private void boilWater(){

        System.out.println("Boiling Water");

    }

    protected abstract void addIngredients();

    protected abstract void brew();

    private void serve(Coffee coffee){

        System.out.println(coffee.getName()+" Ready");

    }

}