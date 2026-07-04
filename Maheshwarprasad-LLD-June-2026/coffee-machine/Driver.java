import coffee.CoffeeMaker;
import command.OrderCommand;
import factory.CoffeeFactory;
import inventory.Inventory;
import inventory.InventoryManager;
import model.Coffee;
import model.CoffeeRecipe;
import model.Ingredient;
import payment_system.CardPayment;
import service.CoffeeService;

/**
 * Coffee Vending Machine
 * Author: Maheshwar Prasad
 * GitHub: maheshwar-prasad
 * Date: 04-Jul-2026
 * Description:
 * Low Level Design implementation of Coffee Vending Machine
 * using SOLID principles and Design Patterns.
 */
public class Driver {

    public static void main(String[] args) {

        Inventory.getInstance().registerObserver(new InventoryManager());

        CoffeeRecipe latteRecipe=new CoffeeRecipe.Builder()
                .addIngredient(Ingredient.WATER,200)
                .addIngredient(Ingredient.MILK,100)
                .addIngredient(Ingredient.COFFEE,20)
                .addIngredient(Ingredient.SUGAR,10)
                .build();

        Coffee latte=new Coffee("Latte",120,latteRecipe);

        CoffeeMaker maker= CoffeeFactory.getMaker("LATTE");

        OrderCommand command=
                new OrderCommand(
                        latte,
                        maker,
                        new CardPayment());

        CoffeeService service=new CoffeeService();
        service.placeOrder(command);
    }
}
/*
 * Output of this Programme
 */
/*Paid using Card : 120.0
Boiling Water
Adding Milk
Preparing Latte
Latte Ready */