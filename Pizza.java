package PizzaGeneraterBills.PizzaGeneraterBills;
public class Pizza {
    private int VegPizzaBasePrice = 300;
    private int NonVegPizzaBasePrice = 400;
    private int ExtraCheesePrice = 80;
    private int ExtraToppingsForVegPizza = 70;
    private int ExtraToppingsForNonVegPizza = 120;
    private int PaperBagPrice = 20;    

    private boolean isVeg;
    private String bill = "";
    private int price = 0;
    private boolean isExtraCheeseAdded = false;
    private boolean isToppingsAdded = false;
    private boolean isTakeAway = false;

    public Pizza(boolean isVeg){
        this.isVeg = isVeg;
        if(isVeg){
            this.price = price + VegPizzaBasePrice;
            bill = bill+"Base Price Of The Pizza: "+VegPizzaBasePrice+"\n";
        } 
        else{
            this.price = price + NonVegPizzaBasePrice;
            bill = bill+"Base Price Of The Pizza: "+NonVegPizzaBasePrice+"\n";
        }
    }

    public void ExtraCheese(){
        if(!isExtraCheeseAdded){
            this.price = price+ExtraCheesePrice;
        }
        isExtraCheeseAdded = true;                
    }

    public void ExtraToppings(){
        if(!isToppingsAdded){
        if(isVeg){
            this.price = price+ExtraToppingsForVegPizza;
        }
        else{
            this.price = price + ExtraToppingsForNonVegPizza;
        }
    }
        isToppingsAdded = true;
    }

    public void TakeAway(){
        isTakeAway = true;
        this.price = price + PaperBagPrice;
    }

    public int getPrice(){
        return this.price;
    }
    

    public String getBill(){
        if(isExtraCheeseAdded){
            this.bill = bill+"Extra Cheese Added: "+ExtraCheesePrice+"\n";
        }
        if(isToppingsAdded){
            if(isVeg){
                this.bill = bill+"Extra Toppings Added: "+ExtraToppingsForVegPizza+"\n";
            }
            else{
                this.bill = bill+"Extra Toppings Added: "+ExtraToppingsForNonVegPizza+"\n";
            }
        }
        if(isTakeAway){
            this.bill = bill + "Paperbag Added: "+PaperBagPrice+"\n";
        }
        bill = bill + "Total Price: "+this.price;
        return this.bill;
    }
}