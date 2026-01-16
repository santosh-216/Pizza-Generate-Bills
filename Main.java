package PizzaGeneraterBills.PizzaGeneraterBills;

public class Main {
    public static void main(String[] args) {
        Pizza rp = new Pizza(true);
        rp.ExtraCheese();
        System.out.println(rp.getBill());
    }
}
