package project;

import java.util.*;

public class Restaurant {

    private String name;
    private List<FoodItem>  menu;

    public Restaurant(String n) {
        this.name = n;
        this.menu = new ArrayList<>();
    }

    public void addMenu(String n, double p) {
        menu.add(new FoodItem(n, p));
    }

    public String getName() {
        return name;
    }

    public List<FoodItem> getMenu() {
        return menu;
    }
}
