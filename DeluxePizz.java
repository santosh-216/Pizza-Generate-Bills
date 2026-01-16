package PizzaGeneraterBills.PizzaGeneraterBills;

public class DeluxePizz extends Pizza {
    public DeluxePizz(boolean isVeg){
        super(isVeg);
        ExtraCheese();
        ExtraToppings();
    }

}
