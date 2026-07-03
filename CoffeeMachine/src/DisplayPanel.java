/*solely for the purpose of displaying the Output and taking input details, this will also validate the input*/

import java.util.*;

public class DisplayPanel {
    Inventory inventory;
    int MAX_COFFESS;
    public static DisplayPanel displayPanel;
    CoffeeBuilder coffeeBuilder;
    Scanner s;
    public static DisplayPanel getDisplayPanelInstace(){
        return (displayPanel == null)? new DisplayPanel() : displayPanel;
    }

    public DisplayPanel(){
        inventory = Inventory.getInventoryInstance();
        s = new Scanner(System.in);
    }

    public void displayWelcomeScreen(){
        System.out.println("\n######### Welcome to Prudhvi Coffee Shop ###########\n");
        System.out.print("\n*--* Please select your coffee from the below list *--*\n");
        displayCoffeeOptions();
        takeUserInput();

    }

    private void takeUserInput(){
        
        int coffeeSelection = takeIntUserInput();
        if(coffeeSelection == 9){
            exitFromApp();
        }
            
        if(coffeeSelection < 1 || coffeeSelection > MAX_COFFESS){
            System.out.println("\nYou have made an incorrect selection, could you please select again?\n");
            takeUserInput();
        }else{
            String selectedCoffee = inventory.getCoffeeName(coffeeSelection);
            System.out.println("You have selected " + selectedCoffee);
            coffeeBuilder = CoffeeBuilder.getCoffeeBuilderInstance();
            coffeeBuilder.coffeeName = selectedCoffee;
            //offer add-ons
            System.out.println("\n Would you like to have addons ? \n 1. Yes \n 2. No");
            int choice = takeIntUserInput();
            if(choice == 2){
                checkOut(coffeeBuilder);
            }else{
                offerAddons(coffeeBuilder);
                checkOut(coffeeBuilder);
            }
        }
       
    }
    private void exitFromApp(){
        System.out.println("\nThank you for visiting! Have a nice Day...\n");
        System.exit(0);
    }
    private void checkOut(CoffeeBuilder coffeeBuilder){
        int orderNum = coffeeBuilder.placeOrder(coffeeBuilder);
        displayOrderDetails();
        double totalBill = coffeeBuilder.calculateTotalBill(orderNum);
        System.out.print("\nHere is your Order Number : "+ orderNum);
        System.out.print("\nHere is your total bill [0.5% service tax included]: ₹"+ Math.round(totalBill));
        System.out.println("\n\nPlease take your bill and wait while we make your coffee... \nHave a nice day!!!\n");
        exitFromApp();

    }
    
    private void displayOrderDetails(){

        System.out.print("\nThank you!, Here are your order details :\n");
        System.out.println("\nCoffee : " + coffeeBuilder.getcoffeeName());
        System.out.println("\nAdditional Milk : " + (coffeeBuilder.getMilk()==true ? "Yes" : "No"));
        System.out.println("\nHot Coffee : " + (coffeeBuilder.getHot() ==true? "Yes" : "No"));
        System.out.println("\nSize : " + coffeeBuilder.getQuantity());
        System.out.println("\nStrong Coffee : " + (coffeeBuilder.getStrong()==true? "Yes" : "No"));
        System.out.println("\nMore Sugar : " + (coffeeBuilder.getSugar()==true? "Yes" : "No"));
        System.out.println("\nMore Water : " + (coffeeBuilder.getWater()==true? "Yes" : "No"));

    }
    
    private int takeIntUserInput(){
        int n = s.nextInt();
        if(n == 9 || n == 44){
            exitFromApp();
        }
        return n;
    }

    private void offerAddons(CoffeeBuilder coffeeBuilder){
        Map<String, Double> addonAndPrices = inventory.getAddonAndPrices();
        int selection;

        System.out.println("\nWould you like to have additional Milk for  ₹" + addonAndPrices.get("Milk") + " ?\n 1. Yes \n 2. No \n33. Exit from Addons \n44. Exit Order");
        selection = takeIntUserInput();
        validateInput(selection);
        coffeeBuilder.setMilk(selection == 1 ? true : false);
        System.out.println("\nWould you like to add more Water for  ₹" +  addonAndPrices.get("Water") + " ? \n 1. Yes \n 2. No \n33. Exit from Addons \n43. Exit Order");
        selection = takeIntUserInput();
        validateInput(selection);
        coffeeBuilder.setWater(selection == 1 ? true : false);
        System.out.println("\nWould you like to have additional Sugar for  ₹" + addonAndPrices.get("Sugar") + " ?\n 1. Yes \n 2. No \n33. Exit from Addons \n44. Exit Order");
        selection = takeIntUserInput();
        validateInput(selection);
        coffeeBuilder.setSugar(selection == 1 ? true : false);
        System.out.println("\nWould you like to have it Strong for ₹" + addonAndPrices.get("Strong") + " ?\n 1. Yes \n 2. No \n33. Exit from Addons \n44. Exit Order");
        selection = takeIntUserInput();
        validateInput(selection);
        coffeeBuilder.setStrong(selection == 1 ? true : false);
        System.out.println("\nWould you like have it very Hot for ₹" + addonAndPrices.get("Hot") + " ? \n 1. Yes \n 2. No \n33. Exit from Addons \n44. Exit Order");
        selection = takeIntUserInput();
        validateInput(selection);
        coffeeBuilder.setHot(selection == 1 ? true : false);

    }

    private void validateInput(int selection){
        // if(selection != 1 && selection != 2){
        //     System.out.println("\nYou have made an incorrect selection, could you please select again?\n");
        // }
        if(selection == 33){
            checkOut(coffeeBuilder);
        } else if(selection == 44 ){
            exitFromApp();
        }
    }

    private void displayCoffeeOptions(){
        
        Map<String, Double> coffeeMap = inventory.getCoffeesAndPrices();
        Map<Integer, String> coffeeSnoMap = inventory.getCoffeesAndSNo();
        MAX_COFFESS = coffeeMap.size();

        System.out.println("\nS.No  Name             Price\n");
        for (int i = 1;i<=coffeeSnoMap.size();i++) {
            System.out.println(i+ ".   "+ coffeeSnoMap.get(i) + "    ₹" + coffeeMap.get(coffeeSnoMap.get(i)));
           
        }
        System.out.println("\n *--* Enter 9 for exit *--* \n");
    }
   
}
