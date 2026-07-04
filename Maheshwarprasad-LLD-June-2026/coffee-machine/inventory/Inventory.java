package inventory;

import model.Ingredient;

import java.util.*;

/**
 * Author: Maheshwar Prasad
 */
public class Inventory {

    private static final Inventory INSTANCE=new Inventory();

    private final Map<Ingredient,Integer> stock=new EnumMap<>(Ingredient.class);

    private final List<InventoryObserver> observers=new ArrayList<>();

    private Inventory(){

        stock.put(Ingredient.WATER,5000);
        stock.put(Ingredient.MILK,3000);
        stock.put(Ingredient.COFFEE,2000);
        stock.put(Ingredient.SUGAR,1000);
        stock.put(Ingredient.FOAM,1000);
        stock.put(Ingredient.CHOCOLATE,1000);

    }

    public static Inventory getInstance(){
        return INSTANCE;
    }

    public void registerObserver(InventoryObserver observer){
        observers.add(observer);
    }

    public boolean hasIngredients(Map<Ingredient,Integer> recipe){

        for(var entry:recipe.entrySet()){

            if(stock.get(entry.getKey())<entry.getValue())
                return false;

        }

        return true;
    }

    public void consume(Map<Ingredient,Integer> recipe){

        recipe.forEach((k,v)-> stock.put(k,stock.get(k)-v));

        notifyIfLow();

    }

    private void notifyIfLow(){

        stock.forEach((k,v)->{

            if(v<200){

                observers.forEach(o->o.update(k+" running low"));

            }

        });

    }
}