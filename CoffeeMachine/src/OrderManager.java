import java.util.*;

public class OrderManager {

    public static int orderNumber;
    public static double totalBill;
    public static Map<Integer, Double> customerOrders;

    public static OrderManager orderManager ;
    public OrderManager() {
            orderNumber = 0;
            totalBill = 0;
            customerOrders = new HashMap<>();
    }
    public static OrderManager getOrderManagerInstance(){
        return (orderManager == null)? new OrderManager() : orderManager;
    }

    public int createNewOrder(){
        orderNumber++;
        totalBill = 0;
        customerOrders.put(orderNumber, totalBill);
        return orderNumber;

    }
    public void deleteNewOrder(int orderNumber){
        
        customerOrders.remove(orderNumber);
        
    }
    public void addBills(int orderNumber, double price){
        customerOrders.put(orderNumber, customerOrders.getOrDefault(orderNumber,0.0)+price);
    }
    public void removeBills(int orderNumber, double price){
        customerOrders.put(orderNumber, customerOrders.getOrDefault(orderNumber,0.0)-price);
    }
    public double getTotalBill(int orderNumber){
        double tax = addTax(orderNumber);
        return tax+customerOrders.get(orderNumber);
    }
    private double addTax(int orderNumber){
        return (customerOrders.get(orderNumber)/100)*0.5;

    }
    
}
