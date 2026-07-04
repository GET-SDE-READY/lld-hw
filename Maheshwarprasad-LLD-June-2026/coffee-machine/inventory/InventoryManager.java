package inventory;

/**
 * Author: Maheshwar Prasad
 */
public class InventoryManager implements InventoryObserver{

    @Override
    public void update(String message) {

        System.out.println("ALERT : "+message);
    }

}