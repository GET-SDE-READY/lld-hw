package service;

import command.OrderCommand;

/**
 * Author: Maheshwar Prasad
 */
public class CoffeeService {

    public void placeOrder(OrderCommand command){

        command.execute();

    }

}