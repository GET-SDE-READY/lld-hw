package coffee;

/**
 * Author: Maheshwar Prasad
 */
public class CappuccinoMaker extends CoffeeMaker{

    @Override
    protected void addIngredients() {

        System.out.println("Adding Foam");

    }

    @Override
    protected void brew() {

        System.out.println("Preparing Cappuccino");

    }

}