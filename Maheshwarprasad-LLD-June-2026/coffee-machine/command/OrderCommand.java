package command;

import coffee.CoffeeMaker;
import model.Coffee;
import payment_system.PaymentStrategy;

/**
 * Author: Maheshwar Prasad
 */
public class OrderCommand implements Command{

    private final Coffee coffee;
    private final CoffeeMaker maker;
    private final PaymentStrategy payment;

    public OrderCommand(Coffee coffee,
            CoffeeMaker maker,
            PaymentStrategy payment){

        this.coffee=coffee;
        this.maker=maker;
        this.payment=payment;

    }

    @Override
    public void execute() {

        payment.pay(coffee.getPrice());

        maker.prepare(coffee);

    }

}