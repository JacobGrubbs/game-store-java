import javax.swing.JOptionPane;

public class GameManager {
    private Customer[] customers;
    private Game[] gamesInStore;
    private int customerCount;
    private int storeGameCount;
    private Customer selectedCustomer;
    private Cart selectedCart;

    private final int MAX_CUSTOMERS = 5;
    private final int MAX_GAMES = 20;

    public static void main(String[] args) {
        GameManager gm = new GameManager();
        gm.mainMenu();
    }

    public GameManager() {
        customers = new Customer[MAX_CUSTOMERS];
        gamesInStore = new Game[MAX_GAMES];
        customerCount = 0;
        storeGameCount = 0;

        // List of games to select from
        gamesInStore[storeGameCount++] = new Game("Elden Ring", "PS5", 59.99);
        gamesInStore[storeGameCount++] = new Game("Call of Duty: Modern Warfare II", "PS5", 69.99);
        gamesInStore[storeGameCount++] = new Game("Minecraft", "PC", 29.99);
        gamesInStore[storeGameCount++] = new Game("Fortnite", "PC", 0.00);
        gamesInStore[storeGameCount++] = new Game("The Legend of Zelda: Breath of the Wild", "Switch", 59.99);
        gamesInStore[storeGameCount++] = new Game("Grand Theft Auto V", "Xbox", 19.99);
        gamesInStore[storeGameCount++] = new Game("Super Mario Odyssey", "Switch", 49.99);
        gamesInStore[storeGameCount++] = new Game("FIFA 23", "PS5", 59.99);
        gamesInStore[storeGameCount++] = new Game("Animal Crossing: New Horizons", "Switch", 59.99);
        gamesInStore[storeGameCount++] = new Game("Cyberpunk 2077", "PC", 39.99);
    }

    public void mainMenu() {
        int choice = -1;
        do {
            try {
                String input = JOptionPane.showInputDialog(
                        "Main Menu:\n" +
                        "1. Manage Customers\n" +
                        "2. Manage Carts\n" +
                        "3. View Store Games\n" +
                        "4. Exit\n\n" +
                        "Enter your choice (1-4):"
                );
                choice = Integer.parseInt(input);

                if (choice == 1) customerMenu();
                else if (choice == 2) cartMenu();
                else if (choice == 3) displayStoreGames();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number.");
            }
        } while (choice != 4);
    }

    public void customerMenu() {
        int choice = -1;
        do {
            try {
                String input = JOptionPane.showInputDialog(
                        "Customer Menu:\n" +
                        "1. Add Customer\n" +
                        "2. Remove Customer\n" +
                        "3. Select Customer\n" +
                        "4. View Customers\n" +
                        "5. Back\n\n" +
                        "Enter your choice (1-5):"
                );
                choice = Integer.parseInt(input);

                switch (choice) {
                    case 1 -> {
                        String name = JOptionPane.showInputDialog("Enter customer name:");
                        addCustomer(name);
                    }
                    case 2 -> {
                        viewAllCustomers();
                        String removeInput = JOptionPane.showInputDialog("Enter customer number to remove:");
                        int index = Integer.parseInt(removeInput) - 1;
                        removeCustomer(index);
                    }
                    case 3 -> {
                        viewAllCustomers();
                        String selectInput = JOptionPane.showInputDialog("Enter customer number to select:");
                        int index = Integer.parseInt(selectInput) - 1;
                        selectCustomer(index);
                    }
                    case 4 -> viewAllCustomers();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number.");
            }
        } while (choice != 5);
    }

    public void cartMenu() {
        if (selectedCustomer == null) {
            JOptionPane.showMessageDialog(null, "No customer selected.");
            return;
        }

        int choice = -1;
        do {
            try {
                String input = JOptionPane.showInputDialog(
                        "Cart Menu:\n" +
                        "1. Add Cart\n" +
                        "2. Select Cart\n" +
                        "3. Add Game to Cart\n" +
                        "4. Remove Game from Cart\n" +
                        "5. View Cart Games\n" +
                        "6. Checkout Cart\n" +
                        "7. Back\n\n" +
                        "Enter your choice (1-7):"
                );
                choice = Integer.parseInt(input);

                switch (choice) {
                    case 1 -> addCartToCustomer();
                    case 2 -> {
                        selectedCustomer.viewAllCarts();
                        String selectInput = JOptionPane.showInputDialog("Enter cart number to select:");
                        int index = Integer.parseInt(selectInput) - 1;
                        selectedCart = selectedCustomer.getCart(index);
                    }
                    case 3 -> {
                        displayStoreGames();
                        String addInput = JOptionPane.showInputDialog("Enter game number to add to cart:");
                        int index = Integer.parseInt(addInput) - 1;
                        addGameToCart(index);
                    }
                    case 4 -> {
                        if (selectedCart != null) {
                            selectedCart.viewCart();
                            String removeInput = JOptionPane.showInputDialog("Enter game number to remove:");
                            int index = Integer.parseInt(removeInput) - 1;
                            removeGameFromCart(index);
                        } else {
                            JOptionPane.showMessageDialog(null, "No cart selected.");
                        }
                    }
                    case 5 -> {
                        if (selectedCart != null) selectedCart.viewCart();
                        else JOptionPane.showMessageDialog(null, "No cart selected.");
                    }
                    case 6 -> {
                        if (selectedCart != null) {
                            double total = checkoutCart();
                            JOptionPane.showMessageDialog(null, "Total price: $" + String.format("%.2f", total));
                        } else {
                            JOptionPane.showMessageDialog(null, "No cart selected.");
                        }
                    }
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number.");
            }
        } while (choice != 7);
    }

    // basic methods for the menus

    public void addCustomer(String name) {
        if (customerCount < customers.length) {
            customers[customerCount++] = new Customer(name);
            JOptionPane.showMessageDialog(null, "Customer added.");
        } else {
            JOptionPane.showMessageDialog(null, "Customer limit reached.");
        }
    }

    public void removeCustomer(int index) {
        if (index >= 0 && index < customerCount) {
            for (int i = index; i < customerCount - 1; i++) {
                customers[i] = customers[i + 1];
            }
            customers[--customerCount] = null;
            JOptionPane.showMessageDialog(null, "Customer removed.");
        } else {
            JOptionPane.showMessageDialog(null, "Invalid customer number.");
        }
    }

    public void viewAllCustomers() {
        String list = "";
        for (int i = 0; i < customerCount; i++) {
            list += (i + 1) + ". " + customers[i].getName() + "\n";
        }
        if (list.isEmpty()) list = "No customers available.";
        JOptionPane.showMessageDialog(null, list);
    }

    public void selectCustomer(int index) {
        if (index >= 0 && index < customerCount) {
            selectedCustomer = customers[index];
            JOptionPane.showMessageDialog(null, "Customer selected: " + selectedCustomer.getName());
        } else {
            JOptionPane.showMessageDialog(null, "Invalid customer number.");
        }
    }

    public void displayStoreGames() {
        String list = "";
        for (int i = 0; i < storeGameCount; i++) {
            list += (i + 1) + ". " + gamesInStore[i].toString() + "\n";
        }
        if (list.isEmpty()) list = "No games available.";
        JOptionPane.showMessageDialog(null, list);
    }

    public void addCartToCustomer() {
        if (selectedCustomer != null) {
            selectedCustomer.addCart(new Cart());
            JOptionPane.showMessageDialog(null, "Cart added.");
        }
    }

    public void addGameToCart(int index) {
        if (selectedCart != null && index >= 0 && index < storeGameCount) {
            selectedCart.addGame(gamesInStore[index]);
            JOptionPane.showMessageDialog(null, "Game added to cart.");
        }
    }

    public void removeGameFromCart(int index) {
        if (selectedCart != null) {
            selectedCart.removeGame(index);
            JOptionPane.showMessageDialog(null, "Game removed from cart.");
        }
    }

    public double checkoutCart() {
        if (selectedCart != null) {
            return selectedCart.getTotalPrice();
        }
        return 0.0;
    }
}