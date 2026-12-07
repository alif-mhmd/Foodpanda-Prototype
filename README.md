A desktop food-ordering application written in Java, inspired by the FoodPanda delivery platform. It lets customers browse restaurants, build a cart, and check out, while an admin manages restaurants and their menus. All data is saved to plain text files, so accounts, restaurants and menus persist between runs.

*Features:*

Customer:
- **Register and log in** with a username and password
- **Browse restaurants** and open any restaurant's menu
- **Add items to a cart** and see a running list of selected items
- **Checkout** with a bill breakdown showing subtotal, discount and total (in BDT)
- **Loyalty system:** customers with 5 or more completed orders become **VIP members** and get an automatic **5% discount** at checkout
- Order count and membership status are shown at the top of the restaurant screen

Admin:
- Log in through a separate admin role
- **Add** new restaurants
- **Delete** existing restaurants
- **Add food items** (name and price) to a selected restaurant's menu

Persistence:
- Customers are stored in `customers.txt`
- Restaurants and menus are stored in `restaurants.txt`
- Files are created automatically on first save and loaded on startup

Project Structure:

```
project/
├── FoodPandaPro.java   # Main class: Swing GUI, screens and app logic
├── Customer.java       # Customer model: credentials, order count, VIP check
├── Restaurant.java     # Restaurant model: name and menu (list of FoodItems)
├── FoodItem.java       # Food item model: name and price
└── FileManager.java    # Saves and loads customers and restaurants from text files
```

Class overview:

| Class | Responsibility |
|---|---|
| `FoodPandaPro` | Entry point. Builds the window and switches between screens (Login, Admin Dashboard, Restaurant List, Menu) using `CardLayout`. Handles login, registration, cart and checkout. |
| `Customer` | Holds username, password and order count. Provides password checking, order counting and VIP eligibility (`orderCount >= 5`). |
| `Restaurant` | Holds a restaurant name and its menu, a list of `FoodItem` objects. |
| `FoodItem` | A single menu item with a name and price in BDT. |
| `FileManager` | Static helper methods to read and write customer and restaurant data. |

Data File Formats:

**customers.txt** — one customer per line:
```
username,password,orderCount
alif,pass123,6
```

**restaurants.txt** — a `REST` line followed by its `ITEM` lines:
```
REST|KFC
ITEM|Zinger Burger|350.0
ITEM|Hot Wings|280.0
REST|Pizza Hut
ITEM|Pepperoni Pizza|900.0
```

Getting Started


Compile and run
The classes are in the `project` package, so place all `.java` files inside a folder named `project`, then from the folder that contains it run:

```bash
javac -d out project/*.java
java -cp out project.FoodPandaPro
```

The `customers.txt` and `restaurants.txt` files are created in the directory you run the program from.

### Default admin login
| Username | Password |
|---|---|
| `admin` | `1234` |

## How to Use

1. **First run:** log in as **Admin** and add a few restaurants and menu items.
2. Log out, choose the **Customer** role, enter a username and password, and click **Register**.
3. Log in as that customer, pick a restaurant, and click **View Menu**.
4. Select items and click **Add to Cart**, then **Checkout** to see your bill.
5. After 5 orders, the account becomes VIP and gets 5% off every checkout.

## Concepts Demonstrated
- Object-oriented design with encapsulated model classes
- Java Swing GUI with `CardLayout` for multi-screen navigation
- Event handling with `ActionListener`
- File I/O with `BufferedReader`, `FileWriter` and `PrintWriter`
- Role-based access (Admin vs Customer)
- Collections (`List`, `ArrayList`) and simple business logic (discounts)

## Known Limitations
- Passwords are stored in plain text in `customers.txt`
- Admin credentials are hardcoded in the source
- Usernames or item names containing `,` or `|` will break the file format
- Admins cannot edit or remove individual menu items, only add them
- Orders themselves are not saved, only each customer's order count

## Possible Improvements
- Hash passwords (e.g. SHA-256 with a salt)
- Store data in a database such as SQLite or MySQL
- Add order history, quantities in the cart, and removing items from the cart
- Let admins edit and delete menu items
