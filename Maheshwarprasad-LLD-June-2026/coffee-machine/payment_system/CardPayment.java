package payment_system;

/**
 * Author: Maheshwar Prasad
 */
public class CardPayment implements PaymentStrategy{

    @Override
    public void pay(double amount) {

        System.out.println("Paid using Card : "+amount);

    }

}