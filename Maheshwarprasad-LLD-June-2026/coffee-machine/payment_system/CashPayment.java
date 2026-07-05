package payment_system;

/**
 * Author: Maheshwar Prasad
 */

public class CashPayment implements PaymentStrategy{

    @Override
    public void pay(double amount) {

        System.out.println("Paid Cash : "+amount);

    }

}