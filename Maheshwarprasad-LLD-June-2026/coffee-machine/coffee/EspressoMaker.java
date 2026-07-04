package coffee;

/**
 * Author: Maheshwar Prasad
 */
public class EspressoMaker extends CoffeeMaker{

    @Override
    protected void addIngredients() {

        System.out.println("Adding Espresso Ingredients");

    }
    @Override
    protected void brew() {

        System.out.println("Brewing Espresso");

    }

}