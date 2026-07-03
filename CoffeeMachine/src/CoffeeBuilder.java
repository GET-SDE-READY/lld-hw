public class CoffeeBuilder {
   
    boolean milk;
    boolean water;
    boolean sugar;
    boolean hot;
    String quantity;
    boolean strong;
    String coffeeName;
    Inventory inventory;

    public static CoffeeBuilder coffeeBuilder;
    OrderManager orderManager;

    public CoffeeBuilder() {
        milk = false;
        water = false;
        sugar = false;
        hot = false;
        quantity = "Medium";
        strong = false;
        coffeeName  = "";
        orderManager =  OrderManager.getOrderManagerInstance();
        inventory = Inventory.getInventoryInstance();
    }

    public static CoffeeBuilder getCoffeeBuilderInstance(){
        return (coffeeBuilder == null)? new CoffeeBuilder() : coffeeBuilder;
    }

    public void buildCoffee( CoffeeBuilder cfb){

    }

     public void setMilk(boolean flag){
        this.milk = flag;
    }
    public void setWater(boolean flag){
        this.water= flag;
    }
    public void setSugar(boolean flag){
        this.sugar = flag;
    }
    public void setHot(boolean flag){
        this.hot = flag;
    }
    public void setQuantity(String quant){
        this.quantity = quant;
    }
    public void setcoffeeName(String cn){
        this.coffeeName = cn;
    }
    public void setStrong(boolean flag){
        this.strong = flag;
    }

    
    public boolean getMilk(){
        return milk;
    }
    public boolean getWater(){
        return water;
    }
    public boolean getSugar(){
        return sugar;
    }
    public boolean getHot(){
        return hot;
    }
    public String getQuantity(){
        return quantity;
    }
    public boolean getStrong(){
        return strong;
    }
    public String getcoffeeName(){
        return coffeeName;
    }
    
    public int placeOrder(CoffeeBuilder cb){
        int orderNum = cb.orderManager.createNewOrder();
        addBills(cb,orderNum);
        return orderNum;
    }
    private void addBills(CoffeeBuilder cb, int orderNum){

        orderManager.addBills(orderNum, inventory.getCoffeesAndPrices().get(cb.coffeeName));
        orderManager.addBills(orderNum, (cb.getMilk() ? inventory.getAddonAndPrices().get("Milk"):0.0));
        orderManager.addBills(orderNum, (cb.getWater() ? inventory.getAddonAndPrices().get("Water"):0.0));
        orderManager.addBills(orderNum, (cb.getHot() ? inventory.getAddonAndPrices().get("Hot"):0.0));
        orderManager.addBills(orderNum, (cb.getStrong() ? inventory.getAddonAndPrices().get("Strong"):0.0));
        orderManager.addBills(orderNum, (cb.getSugar() ? inventory.getAddonAndPrices().get("Sugar"):0.0));

    }
    
    public double calculateTotalBill(int orderNum){
        return orderManager.getTotalBill(orderNum);
    }


}
