import java.util.*;

public class Inventory {
    
    public static Inventory inventory ;
    Map<Integer, String> coffeeSnoMap;
    Map<String, Double> coffeePriceMap;
    Map<Integer, String> addOnsSnoMap;
    Map<String, Double> addOnsPriceMap;

    public Inventory() {
        coffeePriceMap = new HashMap<>();
        coffeeSnoMap = new HashMap<>();
        addOnsSnoMap = new HashMap<>();
        addOnsPriceMap = new HashMap<>();
        getCoffeesInfo();

    }
    public static Inventory getInventoryInstance(){
        return (inventory == null)? new Inventory() : inventory;
    }

    public Map<String, Double> getCoffeesAndPrices(){
       return coffeePriceMap;
    }
    public Map<String, Double> getAddonAndPrices(){
       return addOnsPriceMap;
    }
    public Map<Integer, String> getCoffeesAndSNo(){
       return coffeeSnoMap;
    }

    public String getCoffeeName(int sno){
        return coffeeSnoMap.get(sno);
    }

    private void getCoffeesInfo(){

        coffeePriceMap.put("Nescafe Classic", 120.0);
        coffeePriceMap.put("Continental Extra", 110.50);
        coffeePriceMap.put("Bru Instant", 85.10);
        coffeePriceMap.put("Tata Coffee", 90.50);

        coffeeSnoMap.put(1,"Nescafe Classic");
        coffeeSnoMap.put(2,"Continental Extra");
        coffeeSnoMap.put(3,"Bru Instant");
        coffeeSnoMap.put(4, "Tata Coffee");
        
        addOnsSnoMap.put(1, "Milk");
        addOnsSnoMap.put(2, "Water");
        addOnsSnoMap.put(3, "Sugar");
        addOnsSnoMap.put(4, "Hot");
        addOnsSnoMap.put(5, "Strong");
        
        addOnsPriceMap.put("Milk", 10.0);
        addOnsPriceMap.put("Water", 20.0);
        addOnsPriceMap.put("Sugar", 10.0);
        addOnsPriceMap.put("Hot", 5.0);
        addOnsPriceMap.put("Strong", 15.0);


    }

    

}
