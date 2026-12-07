package project;

import java.io.*;
import java.util.*;

public class FileManager {

    private static final String CUST_FILE = "customers.txt";
    private static final String REST_FILE = "restaurants.txt";

    public static void saveCustomers(List<Customer> list) {
        try (PrintWriter out = new PrintWriter(new FileWriter(CUST_FILE))) {
            for (Customer c : list) {
                out.println(c.getUsername() + "," + c.getPassword() + "," + c.getOrderCount());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Customer> loadCustomers() {
        List<Customer> list = new ArrayList<>();
        File f = new File(CUST_FILE);
        if (!f.exists()) {
            return list;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    list.add(new Customer(parts[0], parts[1], Integer.parseInt(parts[2])));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void saveRestaurants(List<Restaurant> list) {
        // Format: 
        // REST|KFC
        // ITEM|Burger|5.0
        try (PrintWriter out = new PrintWriter(new FileWriter(REST_FILE))) {
            for (Restaurant r : list) {
                out.println("REST|" + r.getName());
                for (FoodItem f : r.getMenu()) {
                    out.println("ITEM|" + f.getName() + "|" + f.getPrice());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Restaurant> loadRestaurants() {
        List<Restaurant> list = new ArrayList<>();
        File f = new File(REST_FILE);
        if (!f.exists()) {
            return list;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            Restaurant currentRest = null;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length >= 2 && parts[0].equals("REST")) {
                    currentRest = new Restaurant(parts[1]);
                    list.add(currentRest);
                } else if (parts.length >= 3 && parts[0].equals("ITEM") && currentRest != null) {
                    try {
                        double price = Double.parseDouble(parts[2]);
                        currentRest.addMenu(parts[1], price);
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping item with invalid price: " + line);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
