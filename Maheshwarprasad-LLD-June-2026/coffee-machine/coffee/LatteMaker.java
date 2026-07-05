package coffee;

/**
 * Author: Maheshwar Prasad
 */
public class LatteMaker extends CoffeeMaker{

    @Override
    protected void addIngredients() {

        System.out.println("Adding Milk");

    }

    @Override
    protected void brew() {

        System.out.println("Preparing Latte");

    }

}