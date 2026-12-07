package project;

public class FoodItem {

    private String name;
    private double price;

    public FoodItem(String n, double p) {
        name = n;
        price = p;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " (BDT " + price + ")";
    }
}
