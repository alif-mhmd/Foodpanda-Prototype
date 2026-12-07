package project;

public class Customer {

    private String username;
    private String password;
    private int orderCount;

    public Customer(String u, String p, int c) {
        this.username = u;
        this.password = p;
        this.orderCount = c;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean checkPassword(String p) {
        return password.equals(p);
    }

    public int getOrderCount() {
        return orderCount;
    }

    public void incrementOrderCount() {
        orderCount++;
    }

    public boolean isEligibleForDiscount() {
        return orderCount >= 5;
    }
}
