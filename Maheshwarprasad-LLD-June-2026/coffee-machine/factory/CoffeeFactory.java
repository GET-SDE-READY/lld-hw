package factory;

import coffee.*;

/**
 * Author: Maheshwar Prasad
 */
public class CoffeeFactory {

    public static CoffeeMaker getMaker(String type){

        return switch(type.toUpperCase()){

            case "ESPRESSO" -> new EspressoMaker();
            case "LATTE" -> new LatteMaker();
            case "CAPPUCCINO" -> new CappuccinoMaker();

            default -> throw new IllegalArgumentException();

        };

    }

}