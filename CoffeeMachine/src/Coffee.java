public class Coffee {
   
    boolean milk;
    boolean water;
    boolean sugar;
    boolean hot;
    String quantity;
    boolean strong;
    String coffeeName;
    public static Coffee  coffee;

    public static Coffee getCoffeeInstance(){
        return (coffee == null)? new Coffee() : coffee;
    }
    public Coffee(){

    }

    public void buildCoffee(Coffee cfb){
            //send message to kitchen
    }
    

}
