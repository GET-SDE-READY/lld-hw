package payment_system;

/**
 * Author: Maheshwar Prasad
 */
public class UpiPayment implements PaymentStrategy{

    @Override
    public void pay(double amount) {

        System.out.println("Paid using UPI : "+amount);

    }

}