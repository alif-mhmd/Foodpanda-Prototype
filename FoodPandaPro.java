package project;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class FoodPandaPro {

    private JFrame window;
    private JPanel mainPanel;
    private CardLayout cardLayout;

    private List<Customer> customers;
    private List<Restaurant> restaurants;
    private Customer loggedInCustomer;

    private final String A_USER = "admin";
    private final String A_PASS = "1234";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FoodPandaPro().start();
            }
        });
    }

    public void start() {
        initData();

        window = new JFrame("FoodPanda");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(600, 700);
        window.setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createLoginPanel(), "LOGIN");

        window.add(mainPanel);
        window.setVisible(true);
    }

    private void initData() {
        customers = FileManager.loadCustomers();
        restaurants = FileManager.loadRestaurants();

    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel title = new JLabel("FoodPanda Login");
        title.setFont(new Font("Times New Roman", Font.BOLD, 24));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] roles = {"Customer", "Admin"};
        JComboBox<String> roleBox = new JComboBox<>(roles);
        roleBox.setMaximumSize(new Dimension(200, 30));

        JTextField userField = new JTextField();
        userField.setMaximumSize(new Dimension(200, 30));

        JPasswordField passField = new JPasswordField();
        passField.setMaximumSize(new Dimension(200, 30));

        JButton loginBtn = new JButton("Login");
        JButton regBtn = new JButton("Register (Customer Only)");
        JLabel msgLabel = new JLabel(" ");
        msgLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        regBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                String role = (String) roleBox.getSelectedItem();
                String u = userField.getText().trim();
                String p = new String(passField.getPassword()).trim();

                if (role.equals("Admin")) {
                    if (u.equals(A_USER) && p.equals(A_PASS)) {
                        mainPanel.add(createAdminPanel(), "ADMIN");
                        cardLayout.show(mainPanel, "ADMIN");
                    } else {
                        msgLabel.setText("Invalid Admin Credentials");
                        msgLabel.setForeground(Color.RED);
                    }
                } else {
                    // Customer Login
                    boolean found = false;
                    for (Customer c : customers) {
                        if (c.getUsername().equals(u) && c.checkPassword(p)) {
                            loggedInCustomer = c;
                            found = true;
                            mainPanel.add(createRestaurantPanel(), "RESTAURANT");
                            cardLayout.show(mainPanel, "RESTAURANT");
                            break;
                        }
                    }
                    if (!found) {
                        msgLabel.setText("Invalid Customer Credentials");
                        msgLabel.setForeground(Color.RED);
                    }
                }
            }
        });

        regBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                String role = (String) roleBox.getSelectedItem();
                if (role.equals("Admin")) {
                    msgLabel.setText("Admins cannot register!");
                    msgLabel.setForeground(Color.RED);
                    return;
                }

                String u = userField.getText().trim();
                String p = new String(passField.getPassword()).trim();

                if (u.isEmpty() || p.isEmpty()) {
                    return;
                }

                boolean exists = customers.stream().anyMatch(new java.util.function.Predicate<Customer>() {
                    @Override
                    public boolean test(Customer c) {
                        return c.getUsername().equals(u);
                    }
                });
                
                if (exists) {
                    msgLabel.setText("User already exists!");
                } else {
                    customers.add(new Customer(u, p, 0));
                    FileManager.saveCustomers(customers);
                    msgLabel.setText("Registered! Please Login.");
                    msgLabel.setForeground(Color.GREEN);
                }
            }
        });

        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        panel.add(new JLabel("Select Role:"));
        panel.add(roleBox);
        panel.add(Box.createVerticalStrut(10));
        panel.add(new JLabel("Username:"));
        panel.add(userField);
        panel.add(new JLabel("Password:"));
        panel.add(passField);
        panel.add(Box.createVerticalStrut(20));
        panel.add(loginBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(regBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(msgLabel);

        return panel;
    }

    private JPanel createAdminPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("ADMIN DASHBOARD - Manage Restaurants");
        title.setFont(new Font("Times New Roman", Font.BOLD, 18));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        DefaultListModel<String> resModel = new DefaultListModel<>();
        for (Restaurant r : restaurants) {
            resModel.addElement(r.getName());
        }
        JList<String> resList = new JList<>(resModel);

        JPanel controls = new JPanel(new GridLayout(3, 2, 5, 5));
        JTextField resNameField = new JTextField();
        JButton addResBtn = new JButton("Add Restaurant");
        JButton delResBtn = new JButton("Delete Restaurant");

        JTextField itemNameField = new JTextField();
        JTextField itemPriceField = new JTextField();
        JButton addItemBtn = new JButton("Add Item to Selected");
        JButton logoutBtn = new JButton("Logout");

        addResBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                String name = resNameField.getText().trim();
                if (!name.isEmpty()) {
                    restaurants.add(new Restaurant(name));
                    FileManager.saveRestaurants(restaurants);
                    resModel.addElement(name);
                    resNameField.setText("");
                    JOptionPane.showMessageDialog(window, "Restaurant Added!");
                }
            }
        });


        delResBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                int idx = resList.getSelectedIndex();
                if (idx >= 0) {
                    restaurants.remove(idx);
                    FileManager.saveRestaurants(restaurants);
                    resModel.remove(idx);
                    JOptionPane.showMessageDialog(window, "Restaurant Deleted!");
                } else {
                    JOptionPane.showMessageDialog(window, "Select a restaurant first!");
                }
            }
        });


        addItemBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                int idx = resList.getSelectedIndex();
                if (idx >= 0) {
                    try {
                        String iName = itemNameField.getText().trim();
                        double iPrice = Double.parseDouble(itemPriceField.getText().trim());

                        if (!iName.isEmpty()) {
                            restaurants.get(idx).addMenu(iName, iPrice);
                            FileManager.saveRestaurants(restaurants);
                            itemNameField.setText("");
                            itemPriceField.setText("");
                            JOptionPane.showMessageDialog(window, "Item added to " + restaurants.get(idx).getName());
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(window, "Price must be a number!");
                    }
                } else {
                    JOptionPane.showMessageDialog(window, "Select a restaurant to add items to!");
                }
            }
        });

        logoutBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                cardLayout.show(mainPanel, "LOGIN");
            }
        });


        controls.add(new JLabel("New Rest. Name:"));
        controls.add(resNameField);
        controls.add(addResBtn);
        controls.add(delResBtn);
        controls.add(new JLabel("Item Name:"));
        controls.add(itemNameField);
        controls.add(new JLabel("Price:"));
        controls.add(itemPriceField);
        controls.add(addItemBtn);
        controls.add(logoutBtn);

        panel.add(title, BorderLayout.NORTH);
        panel.add(new JScrollPane(resList), BorderLayout.CENTER);
        panel.add(controls, BorderLayout.SOUTH);

        return panel;
    }


    private JPanel createRestaurantPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        header.add(new JLabel("User: " + loggedInCustomer.getUsername() + " | Orders: " + loggedInCustomer.getOrderCount()));

        if (loggedInCustomer.isEligibleForDiscount()) {
            JLabel vip = new JLabel("🌟 VIP MEMBER (5% Discount)");
            vip.setForeground(Color.GREEN);
            header.add(vip);
        } else {
            header.add(new JLabel("Regular Member"));
        }

        DefaultListModel<String> model = new DefaultListModel<>();
        for (Restaurant r : restaurants) {
            model.addElement(r.getName());
        }
        JList<String> list = new JList<>(model);

        JButton openBtn = new JButton("View Menu");
        JButton logoutBtn = new JButton("Logout");

        openBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                int idx = list.getSelectedIndex();
                if (idx >= 0) {
                    mainPanel.add(createMenuPanel(restaurants.get(idx)), "MENU");
                    cardLayout.show(mainPanel, "MENU");
                }
            }
        });

        logoutBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                loggedInCustomer = null;
                cardLayout.show(mainPanel, "LOGIN");
            }
        });

        JPanel bot = new JPanel();
        bot.add(openBtn);
        bot.add(logoutBtn);

        panel.add(header, BorderLayout.NORTH);
        panel.add(new JScrollPane(list), BorderLayout.CENTER);
        panel.add(bot, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createMenuPanel(Restaurant r) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel title = new JLabel("Menu: " + r.getName());
        title.setFont(new Font("Times New Roman", Font.BOLD, 18));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        DefaultListModel<FoodItem> model = new DefaultListModel<>();
        for (FoodItem f : r.getMenu()) {
            model.addElement(f);
        }
        JList<FoodItem> list = new JList<>(model);

        JTextArea cartArea = new JTextArea(5, 20);
        cartArea.setEditable(false);
        List<FoodItem> cart = new ArrayList<>();

        JButton addBtn = new JButton("Add to Cart");
        JButton checkoutBtn = new JButton("Checkout");
        JButton backBtn = new JButton("Back");

        addBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                FoodItem sel = list.getSelectedValue();
                if (sel != null) {
                    cart.add(sel);
                    cartArea.append(sel.getName() + " - BDT" + sel.getPrice() + "\n");
                }
            }
        });

        checkoutBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                performCheckout(cart);
            }
        });

        backBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                mainPanel.add(createRestaurantPanel(), "RESTAURANT");
                cardLayout.show(mainPanel, "RESTAURANT");
            }
        });

        JPanel bot = new JPanel();
        bot.add(addBtn);
        bot.add(checkoutBtn);
        bot.add(backBtn);

        panel.add(title, BorderLayout.NORTH);
        panel.add(new JScrollPane(list), BorderLayout.CENTER);
        panel.add(new JScrollPane(cartArea), BorderLayout.EAST);
        panel.add(bot, BorderLayout.SOUTH);
        return panel;
    }

    private void performCheckout(List<FoodItem> cart) {
        if (cart.isEmpty()) {
            return;
        }

        double subtotal = 0;
        for (FoodItem f : cart) {
            subtotal += f.getPrice();
        }

        boolean vip = loggedInCustomer.isEligibleForDiscount();
        double discount = vip ? subtotal * 0.05 : 0;
        double total = subtotal - discount;

        String msg = "Subtotal: BDT" + String.format("%.2f", subtotal) + "\n"
                + (vip ? "VIP Discount: -BDT" + String.format("%.2f", discount) + "\n" : "")
                + "Total: BDT" + String.format("%.2f", total);

        JOptionPane.showMessageDialog(window, msg);

        loggedInCustomer.incrementOrderCount();
        FileManager.saveCustomers(customers);

        mainPanel.add(createRestaurantPanel(), "RESTAURANT");
        cardLayout.show(mainPanel, "RESTAURANT");
    }
}