package assignment;

import java.util.Scanner;
import java.util.ArrayList;

public class ComputerRetailSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static UserManager userManager = new UserManager(10);
    private static Customer currentUser;
    private static ProductManager productManager = new ProductManager();
    private static ArrayList<Product> products;
    private static Cart cart;
    private static CartItem[] items;
    private static ArrayList<Order> orders;

    public static void main(String[] args) {
        productManager.initialiseProduct(new Product[]{
            new Laptop("MacBook Air", 4299.00, 3, 8, 256),
            new Laptop("Dell XPS 13", 5199.00, 5, 16, 512),
            new Laptop("Asus Vivobook", 2999.00, 5, 8, 256),
            new Keyboard("Razer BlackWidow", 499.00, 12, "Green", false, "Mechanical"),
            new Keyboard("Logitech K380", 139.00, 7, "Grey", true, "Membrane"),
            new Keyboard("Keychron K2", 299.00, 15, "Black", true, "Mechanical"),
            new Mouse("Logitech MX Master 3", 399.00, 10, "Grey", true),
            new Mouse("Razer DeathAdder", 259.00, 11, "Black", false),
            new Mouse("Microsoft Mouse", 89.00, 13, "Blue", true),
            new Headphone("Sony WH-1000XM4", 1299.00, 20, "Black", true, true),
            new Headphone("Apple AirPods Max", 2399.00, 17, "Silver", true, true),
            new Headphone("Technica ATH-M50x", 799.00, 10, "Black", false, false)
        });
        while (true) {
            System.out.println("  _______        _     __  __            _   ");
            System.out.println(" |__   __|      | |   |  \\/  |          | |  ");
            System.out.println("    | | ___  ___| |__ | \\  / | __ _ _ __| |_ ");
            System.out.println("    | |/ _ \\/ __| '_ \\| |\\/| |/ _` | '__| __|");
            System.out.println("    | |  __/ (__| | | | |  | | (_| | |  | |_ ");
            System.out.println("    |_|\\___|\\___|_| |_|_|  |_|\\__,_|_|   \\__|");
            System.out.println("========[ Your Tech Shopping Destination ]========");
            System.out.println("Welcome to TechMart,");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("0. Exit");
            int choice = getChoice();
            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    register();
                    break;
                case 0:
                    exit();
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.\n");
            }
        }
    }
      
    public static int getChoice(){
        boolean continueInput = true;
        int number = 0;
        do{
            try{
                System.out.print("Enter your choice: ");
                number = scanner.nextInt();
                continueInput = false;
            }
            catch (Exception ex){
                System.out.println("\nPlease enter a valid number.");
                scanner.nextLine();
            }
        } while (continueInput);
        return number;
    }
    
    public static int getQuantity(){
        boolean continueInput = true;
        int number = 0;
        do{
            try{
                System.out.print("Enter quantity: ");
                number = scanner.nextInt();
                continueInput = false;
            }
            catch (Exception ex){
                System.out.println("\nPlease enter a valid number.");
                scanner.nextLine();
            }
        } while (continueInput);
        return number;
    }
    
    public static void login(){
        scanner.nextLine();
        System.out.println("\n---------------------------------------");
        System.out.println("               LOGIN PAGE              ");
        System.out.println("---------------------------------------");
        System.out.print("Username: ");
        String username = scanner.next();
        System.out.print("Password: ");
        String password = scanner.next();
        if (userManager.isAdmin(username, password)){
            currentUser = null;
            System.out.println("-------------------------------------");
            System.out.println("         ADMIN ACCESS GRANTED        ");
            System.out.println("-------------------------------------");
            adminMenu();
        }
        else if (userManager.login(username, password)){
            currentUser = userManager.getCurrentUser();
            cart = currentUser.getCart();
            System.out.println("-------------------------------------");
            System.out.println("           LOGIN SUCCESSFUL          ");
            System.out.println("-------------------------------------");
            customerMenu();
        }
    }
    
    public static void register(){
        if (!userManager.validateCount()){
            return;
        }
        System.out.println("\n---------------------------------------");
        System.out.println("             REGISTER PAGE             ");
        System.out.println("---------------------------------------");
        System.out.println("The username's length should be at least 3 characters.");
        String name;
        do{
            System.out.print("Username: ");
            name = scanner.next();
        } while (!userManager.validateName(name));
        
        System.out.println("The password's length should be at least 8 characters.");
        String pass;
        do{
            System.out.print("Password: ");
            pass = scanner.next();
        } while (!userManager.validatePass(pass));
        userManager.register(name, pass);
    }
    
    public static void adminMenu(){
        while (true){
            System.out.println("\n---------------------------------------");
            System.out.println("               ADMIN PAGE              ");
            System.out.println("---------------------------------------");
            System.out.println("1. Manage Product");
            System.out.println("2. View Order");
            System.out.println("0. Logout");
            int choice = getChoice();
            switch (choice) {
                case 1:
                    category();
                    break;
                case 2:
                    orders = Order.getOrderList();
                    orderHistory(orders);
                    break;
                case 0:
                    System.out.println("You have logged out successfully.\n");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.\n");
            }
        }
    }
    
    public static void customerMenu(){
        while (true){
            System.out.println("\n---------------------------------------");
            System.out.println("               MAIN PAGE               ");
            System.out.println("---------------------------------------");
            System.out.println("Welcome, " + currentUser.getUsername());
            System.out.println("1. Shop");
            System.out.println("2. View Cart");
            System.out.println("3. View Order History");
            System.out.println("0. Logout");
            int choice = getChoice();
            switch (choice) {
                case 1:
                    shop();
                    break;
                case 2:
                    cart();
                    break;
                case 3:
                    orders = currentUser.getOrderHistory();
                    orderHistory(orders);
                    break;
                case 0:
                    userManager.setCurrentUser(null);
                    System.out.println("You have logged out successfully.\n");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.\n");
            }
        }
    }

    public static void shop(){
        boolean backToMenu;
        while (true){
            if (cart.isFull()){
                return;
            }
            System.out.println("\n---------------------------------------");
            System.out.println("                  SHOP                 ");
            System.out.println("---------------------------------------");
            System.out.println("1. View products by category");
            System.out.println("2. Search products");
            System.out.println("0. Back");
            int choice = getChoice();
            switch (choice){
                case 1:
                    backToMenu = category();
                    if (backToMenu){
                        return;
                    }
                    break;
                case 2:
                    backToMenu = search();
                    if (backToMenu){
                        return;
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    public static boolean category(){
        while (true){
            System.out.println("\n---------------------------------------");
            System.out.println("                CATEGORY               ");
            System.out.println("---------------------------------------");
            ArrayList<String> categories = productManager.getAllCategory();
            for (int i = 0; i < categories.size(); i++){
                System.out.println((i + 1) + ". " + categories.get(i));
            }
            System.out.println("0. Back");
            
            int choice = getChoice();
            if (choice == 0){
                return false;
            }
            else if (choice < 1 || choice > categories.size()){
                System.out.println("Invalid choice! Please try again.");
            }
            else{
                String selectedCategory = categories.get(choice - 1);
                boolean backToMenu = product(selectedCategory);
                if (backToMenu){
                    return backToMenu;
                }
            }
        }
    }
    
    public static boolean product(String category){
        while (true){
            System.out.println("\n-----------------------------------------------------------");
            System.out.println("                          PRODUCT                          ");
            System.out.println("-----------------------------------------------------------");
            switch(category){
                case "Laptop":
                    System.out.printf("   %-20s  %-11s  %-2s  %-4s  %s\n", "Description", "Price", "Qty", "RAM", "Storage");
                    break;
                case "Keyboard":
                    System.out.printf("   %-20s  %-11s %-2s   %-6s  %-8s  %s\n", "Description", "Price", "Qty", "Color", "Wireless", "Type");
                    break;
                case "Mouse":
                    System.out.printf("   %-20s  %-11s %-2s   %-6s  %-8s\n", "Description", "Price", "Qty", "Color", "Wireless");
                    break;
                case "Headphone":
                    System.out.printf("   %-20s  %-11s %-2s   %-6s  %-8s %s\n", "Description", "Price", "Qty", "Color", "Wireless", "Microphone");
                    break;
            }
            products = productManager.getProductByCategory(category);
            if (currentUser == null){
                return manageProduct(products, category);
            }
            else{
                return selectAndAddProduct(products, false);
            }
        }
    }
    
    public static boolean search(){
        System.out.println("\n---------------------------------------");
        System.out.println("            SEARCH PRODUCTS            ");
        System.out.println("---------------------------------------");
        System.out.print("Enter product name: ");
        scanner.nextLine();
        String name = scanner.nextLine();
        System.out.printf("   %-20s  %-11s %s\n", "Description", "Price", "Qty");
        products = productManager.getProductBySearch(name);
        return selectAndAddProduct(products, true);
    }
    
    public static boolean selectAndAddProduct(ArrayList<Product> products, boolean Search) {
        while (true) {
            if (products.isEmpty()) {
                System.out.println("No products available.");
                return false;
            }
            
            if (!Search){
                for (int i = 0; i < products.size(); i++) {
                    System.out.println((i + 1) + ". " + products.get(i));
                }
            }
            else{
                for (int i = 0; i < products.size(); i++) {
                    System.out.println((i + 1) + ". " + products.get(i).searchDetail());
                }
            }
            System.out.println("0. Back");

            int index = getChoice();
            if (index == 0) {
                return false;
            }
            else if (index < 1 || index > products.size()){
                System.out.println("Invalid choice! Please try again.");
            }
            else{
                Product selectedProduct = products.get(index - 1);
                int stockLeft = selectedProduct.getStockQuantity();
                if (stockLeft <= 0){
                    System.out.println("This product is out of stock.");
                    return false;
                }
                
                boolean alreadyInCart = false;
                int quantity;
                do{
                    quantity = getQuantity();
                    if (quantity < 1 || quantity > stockLeft) {
                        System.out.println("Invalid quantity! Please try again.");
                    }
                } while (quantity < 1 || quantity > stockLeft);
                items = cart.getCartItem();
                for (int i = 0; i < cart.getItemCount(); i++){
                    if (selectedProduct.equals(items[i].getProduct())){
                        alreadyInCart = true;
                        cart.addItem(selectedProduct, quantity, alreadyInCart);
                        break;
                    }
                }
                if (!alreadyInCart){
                    cart.addItem(selectedProduct, quantity);
                }
                
                while (true){
                    System.out.println("\nWhat would you like to do next?");
                    System.out.println("1. Add more item");
                    System.out.println("0. Main menu");
                    int choice = getChoice();
                    System.out.println("");
                    switch (choice){
                        case 1:
                            if (cart.isFull()){
                                System.out.println("Returning to main menu...");
                                return true;
                            }
                            return false;
                        case 0:
                            return true;
                        default:
                            System.out.println("Invalid choice! Please try again.");
                    }
                }
            }
        }
    }

    public static boolean manageProduct(ArrayList<Product> products, String category){
        while (true) {
            if (products.isEmpty()) {
                System.out.println("No products available.");
                return false;
            }

            for (int i = 0; i < products.size(); i++) {
                System.out.println((i + 1) + ". " + products.get(i));
            }
            
            System.out.println("\nOptions:");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("0. Back");
            int choice = getChoice();
            switch (choice) {
                case 1:
                    addProduct(category);
                    return true;
                case 2 :
                    if (!products.isEmpty()) {
                        editProduct(products, category);
                    }
                    else{
                        System.out.println("No products to edit.");
                    }
                    return true;
                case 3:
                    if (!products.isEmpty()) {
                        deleteProduct(products);
                    }
                    else{
                        System.out.println("No products to delete.");
                    }
                    return true;
                case 0:
                    return true;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
    
    public static void addProduct(String category){
        scanner.nextLine();
        boolean continueInput = true;
        double price = 0;
        int quantity = 0;
        System.out.print("\nEnter name: ");
        String name = scanner.nextLine();
        do {
            try {
                System.out.print("Enter price: ");
                price = scanner.nextDouble();
                if (price > 0){
                    continueInput = false;
                }
                else{
                    System.out.println("\nInvalid price! Please try again.");
                }
            }
            catch (Exception ex){
                System.out.println("\nPlease enter a valid number.");
                scanner.nextLine();
            }
        } while (continueInput);
        continueInput = true;
        do {
            try {
                System.out.print("Enter quantity: ");
                quantity = scanner.nextInt();
                if (quantity > 0){
                    continueInput = false;
                }
                else{
                    System.out.println("\nInvalid quantity! Please try again.");
                }
            }
            catch (Exception ex){
                System.out.println("\nPlease enter a valid number.");
                scanner.nextLine();
            }
        } while (continueInput);
        
        int ram = 0;
        int storage = 0;
        if (category.equals("Laptop")){
            continueInput = true;
            do {
                try {
                    System.out.print("Enter RAM: ");
                    ram = scanner.nextInt();
                    if (ram > 0){
                        continueInput = false;
                    }
                    else{
                        System.out.println("\nInvalid RAM! Please try again.");
                    }
                }
                catch (Exception ex){
                    System.out.println("\nPlease enter a valid number.");
                    scanner.nextLine();
                }
            } while (continueInput);
            continueInput = true;
            do {
                try {
                    System.out.print("Enter storage size: ");
                    storage = scanner.nextInt();
                    if (storage > 0){
                        continueInput = false;
                    }
                    else{
                        System.out.println("\nInvalid storage size! Please try again.");
                    }
                }
                catch (Exception ex){
                    System.out.println("\nPlease enter a valid number.");
                    scanner.nextLine();
                }
            } while (continueInput);
            productManager.addProduct(new Laptop(name, price, quantity, ram, storage));
        }
        else{
            System.out.print("Enter color: ");
            String color = scanner.next();
            scanner.nextLine();
            boolean isWireless = false;
            while (true) {
                System.out.print("Enter wireless capability (true/false): ");
                String input = scanner.nextLine().trim().toLowerCase();

                if (input.equals("true")){
                    isWireless = true;
                    break;
                }
                else if (input.equals("false")){
                    isWireless = false;
                    break;
                }
                else{
                    System.out.println("\nPlease enter either 'true' or 'false'.");
                }
            }
            
            if (category.equals("Keyboard")) {
                System.out.print("Enter keyboard type: ");
                String type = scanner.nextLine();
                productManager.addProduct(new Keyboard(name, price, quantity, color, isWireless, type));
            }
            else if (category.equals("Mouse")){
                productManager.addProduct(new Mouse(name, price, quantity, color, isWireless));
            }
            else if (category.equals("Headphone")){
                boolean hasMic = false;
                while (true) {
                    System.out.print("Enter microphones capability (true/false): ");
                    String input = scanner.nextLine().trim().toLowerCase();

                    if (input.equals("true")){
                        hasMic = true;
                        break;
                    }
                    else if (input.equals("false")){
                        hasMic = false;
                        break;
                    }
                    else{
                        System.out.println("\nPlease enter either 'true' or 'false'.");
                    }
                }
                productManager.addProduct(new Headphone(name, price, quantity, color, isWireless, hasMic));
            }
        }
    }
    
    public static void editProduct(ArrayList<Product> products, String category){
        System.out.println("\nSelect items to adjust (by number):");
        int index = getChoice();
        if (index == 0){
            return;
        }
        else if (index < 1 || index > products.size()){
            System.out.println("Invalid choice! Please try again.");
        }
        else{
            Product selectedProduct = products.get(index - 1);
            System.out.println("\nOptions:");
            System.out.println("1. Edit name");
            System.out.println("2. Edit price");
            System.out.println("3. Edit quantity");
            
            if (category.equals("Laptop")){
                System.out.println("4. Edit RAM");
                System.out.println("5. Edit storage size");
            }
            else{
                System.out.println("4. Edit color");
                System.out.println("5. Edit wireless capability");
                if (category.equals("Keyboard")){
                    System.out.println("6. Edit keyboard type");
                }
                else if (category.equals("Headphone")){
                    System.out.println("6. Edit microphone capability");
                }
            }
            System.out.println("0. Back");
            int choice = getChoice();
            scanner.nextLine();
            boolean continueInput = true;
            switch(choice){
                case 1:
                    System.out.print("\nEnter name: ");
                    String name = scanner.nextLine();
                    selectedProduct.setProductName(name);
                    break;
                case 2:
                    continueInput = true;
                    double price = 0;
                    do{
                        try{
                            System.out.print("Enter price: ");
                            price = scanner.nextDouble();
                            if (price > 0){
                                selectedProduct.setPrice(price);
                                continueInput = false;
                            }
                            else{
                                System.out.println("\nInvalid price! Please try again.");
                            }
                        }
                        catch (Exception ex){
                            System.out.println("\nPlease enter a valid number.");
                            scanner.nextLine();
                        }
                    } while (continueInput);
                    break;
                case 3:
                    continueInput = true;
                    int quantity = 0;
                    do {
                        try{
                            System.out.print("Enter quantity: ");
                            quantity = scanner.nextInt();
                            if (quantity > 0) {
                                selectedProduct.setStockQuantity(quantity);
                                continueInput = false;
                            }
                            else{
                                System.out.println("\nInvalid quantity! Please try again.");
                            }
                        }
                        catch (Exception ex){
                            System.out.println("\nPlease enter a valid number.");
                            scanner.nextLine();
                        }
                    } while (continueInput);
                    break;
                case 4:
                    if (category.equals("Laptop")){
                        continueInput = true;
                        int ram = 0;
                        do {
                            try{
                                System.out.print("Enter RAM: ");
                                ram = scanner.nextInt();
                                if (ram > 0) {
                                    ((Laptop) selectedProduct).setRam(ram);
                                    continueInput = false;
                                }
                                else{
                                    System.out.println("Invalid ram!");
                                }
                            }
                            catch (Exception ex){
                                System.out.println("\nPlease enter a valid number.");
                                scanner.nextLine();
                            }
                        } while (continueInput);
                    }
                    else{
                        scanner.nextLine();
                        System.out.print("Enter color: ");
                        String color = scanner.nextLine();
                        ((Accessory) selectedProduct).setColor(color);
                    }
                    break;
                case 5:
                    if (category.equals("Laptop")){
                        continueInput = true;
                        int storage = 0;
                        do {
                            try {
                                System.out.print("Enter storage size: ");
                                storage = scanner.nextInt();
                                if (storage > 0) {
                                    ((Laptop) selectedProduct).setStorage(storage);
                                    continueInput = false;
                                }
                                else {
                                    System.out.println("Invalid storage!");
                                }
                            }
                            catch (Exception ex){
                                System.out.println("\nPlease enter a valid number.");
                                scanner.nextLine();
                            }
                        } while (continueInput);
                    }
                    else{
                        boolean isWireless = false;
                        while (true) {
                            System.out.print("Enter wireless capability (true/false): ");
                            String input = scanner.nextLine().trim().toLowerCase();

                            if (input.equals("true")){
                                isWireless = true;
                                break;
                            }
                            else if (input.equals("false")){
                                isWireless = false;
                                break;
                            }
                            else{
                                System.out.println("\nPlease enter either 'true' or 'false'.");
                            }
                        }
                        ((Accessory) selectedProduct).setIsWireless(isWireless);
                    }
                    break;
                case 6:
                    if (category.equals("Keyboard")){
                        System.out.print("Enter keyboard type: ");
                        String type = scanner.nextLine();
                        ((Keyboard) selectedProduct).setType(type);
                    }
                    else if (category.equals("Headphone")) {
                        boolean hasMic = false;
                        while (true) {
                            System.out.print("Enter microphone capability (true/false): ");
                            String input = scanner.nextLine().trim().toLowerCase();

                            if (input.equals("true")) {
                                hasMic = true;
                                break;
                            } else if (input.equals("false")) {
                                hasMic = false;
                                break;
                            } else {
                                System.out.println("\nPlease enter either 'true' or 'false'.");
                            }
                        }
                        System.out.print("Enter microphone capability (true/false): ");
                        ((Headphone) selectedProduct).setHasMic(hasMic);
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
    
    public static void deleteProduct(ArrayList<Product> products){
        System.out.println("\nSelect items to adjust (by number):");
        int index = getChoice();
        if (index == 0){
        }
        else if (index < 1 || index > products.size()){
            System.out.println("Invalid choice! Please try again.");
        }
        else{
            productManager.deleteProduct(products.get(index - 1));
        }
    }
    
    public static void cart(){
        while (true){
            System.out.println("\n---------------------------------------");
            System.out.println("                  CART                 ");
            System.out.println("---------------------------------------");
            System.out.printf("   %-20s  %-3s  %s\n", "Description", "Qty", "Price");
            cart.displayCart();
            System.out.println("---------------------------------------");
            System.out.println("1. Adjust item quantity");
            System.out.println("2. Remove item");
            System.out.println("3. Checkout");
            System.out.println("0. Back");
            int choice = getChoice();
            switch (choice){
                case 1:
                    if (cart.getItemCount() != 0){
                        System.out.println("\nSelect items to adjust (by number):");
                        int index = getChoice();
                        items = cart.getCartItem();
                        if (index >= 1 && index <= cart.getItemCount()){
                            int quantity = getQuantity();
                            cart.adjustQuantity(items[index - 1].getProduct(), quantity);
                        }
                        else{
                            System.out.println("Invalid item number.");
                        }
                        break;
                    }
                    else{
                        System.out.println("You have no items to adjust.");
                        break;
                    }
                case 2:
                    if (cart.getItemCount() != 0){
                        System.out.println("\nSelect item to remove (by number): ");
                        int removeIndex = getChoice();
                        items = cart.getCartItem();
                        if (removeIndex >= 1 && removeIndex <= cart.getItemCount()){
                            cart.removeItem(items[removeIndex - 1].getProduct());
                        }
                        else{
                            System.out.println("Invalid item number.");
                        }
                        break;
                    }
                    else{
                        System.out.println("You have no items to remove.");
                        break;
                    }
                case 3:
                    if (cart.getItemCount() != 0){
                        checkout();
                        break;
                    }
                    else{
                        System.out.println("You have no items to checkout.");
                        break;
                    }
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    public static void checkout(){
        double total = cart.getTotal();
        int pointsToRedeem = handleLoyaltyRedemption(total);
        double discountAmount = Discount.applyDiscount(pointsToRedeem);
        double finalAmount;
        while (true){
            System.out.println("\n---------------------------------------");
            System.out.println("                CHECKOUT               ");
            System.out.println("---------------------------------------");
            System.out.printf("Subtotal            : RM %10.2f\n", total);
            System.out.printf("Discount amount     : RM %10.2f\n", discountAmount);
            finalAmount = total - discountAmount;
            System.out.printf("Total after discount: RM %10.2f\n", finalAmount);
            System.out.println("---------------------------------------");
            
            Payment payment = selectPaymentMethod(finalAmount);

            if (payment == null) {
                System.out.println("Payment cancelled.");
                return;
            }

            if (handlePayment(payment)) {
                CartItem[] cartItemsCopy = cart.getCartItemCopy();
                Order newOrder = new Order(cartItemsCopy, finalAmount, payment, currentUser);
                currentUser.addOrder(newOrder);
                Order.addToOrderList(newOrder);
                cart.clearCart();
                currentUser.redeemLoyaltyPoint(pointsToRedeem);
                currentUser.addLoyaltyPoint((int)finalAmount);
                return;
            } else {
                System.out.println("Payment failed. Please try again.");
            }
        }
    }
    
    public static int handleLoyaltyRedemption(double total){
        String choice;
        do{
            System.out.print("Do you want to redeem points? (y/n): ");
            choice = scanner.next();
            if (choice.equalsIgnoreCase("y")) {
                System.out.println("\n---------------------------------------");
                System.out.println("             POINT REDEMPTION          ");
                System.out.println("---------------------------------------");
                System.out.println("Every single point worths RM 0.10.\nDiscount amount is capped at 30% of total amount.");
                System.out.println("Current points: " + currentUser.getLoyaltyPoint());
                
                int maxPoint = Math.min(currentUser.getLoyaltyPoint(), Discount.getMaxPoint(total));
                
                if (maxPoint == 0){
                    System.out.println("You do not have enough points to redeem.");
                    return 0;
                }

                System.out.println("Max points you can redeem: " + maxPoint);
                int pointsToRedeem = getChoice();
                if (pointsToRedeem >= 0 && pointsToRedeem <= maxPoint){
                    return pointsToRedeem;
                }
                else{
                    System.out.println("Invalid loyalty points!");
                }
            }
            else if (choice.equalsIgnoreCase("n")){
            }
            else{
                System.out.println("Invalid choice! Please try again.");
            }
        } while (!choice.equalsIgnoreCase("n"));
        return 0;
    }
    
    private static Payment selectPaymentMethod(double amount) {
        while (true) {
            System.out.println("\nSelect payment method");
            System.out.println("1. Cash");
            System.out.println("2. Touch 'n Go");
            System.out.println("3. Debit Card");
            System.out.println("0. Cancel Payment");

            int choice = getChoice();

            switch (choice) {
                case 1:
                    return new CashPayment(amount);
                case 2:
                    System.out.print("\nEnter phone number: ");
                    String phoneNumber = scanner.next();
                    System.out.print("Enter PIN: ");
                    String pin = scanner.next();
                    TnGPayment tngPayment = new TnGPayment(amount, phoneNumber, pin);
                    if (!tngPayment.validatePhoneNumber() || !tngPayment.validatePin()) {
                        System.out.println("Invalid phone number or PIN format.");
                        continue;
                    }
                    return tngPayment;
                case 3:
                    System.out.print("\nEnter card number: ");
                    String cardNumber = scanner.next();
                    System.out.print("Enter expiry date (MM/YY): ");
                    String expiryDate = scanner.next();
                    System.out.print("Enter CVV: ");
                    String cvv = scanner.next();
                    CardPayment cardPayment = new CardPayment(amount, cardNumber, expiryDate, cvv);
                    if (!cardPayment.validateCardNumber() || 
                        !cardPayment.validateExpiryDate() || 
                        !cardPayment.validateCVV()) {
                        System.out.println("Invalid card details.");
                        continue;
                    }
                    return cardPayment;
                case 0:
                    return null;
                default:
                    System.out.println("Invalid choice. Please select again.");
            }
        }
    }
    
    private static boolean handlePayment(Payment payment) {
        return payment.processPayment();
    }
    
    public static void orderHistory(ArrayList<Order> orders){
        while (true){
            System.out.println("\n-----------------------------------------------------------");
            System.out.println("                       ORDER HISTORY                       ");
            System.out.println("-----------------------------------------------------------");
            if (orders.isEmpty()){
                System.out.println("No orders found.");
                return;
            }
            for (int i = 0; i < orders.size(); i++){
                Order order = orders.get(i);
                System.out.printf("%d. Order ID: %d | Status: %s | Total: RM %.2f\n",
                i + 1, order.getOrderID(), order.getStatus(), order.getTotal());
            }
            System.out.println("0. Back");
            System.out.println("-----------------------------------------------------------");
            System.out.println("Enter the number of the order to view details.");
            int choice = getChoice();
            if (choice > 0 && choice <= orders.size()) {
                if (currentUser == null){
                    orderEdit(choice);
                }
                else {
                    orderCancel(choice);
                }
            }
            else if (choice == 0){
                return;
            }
            else{
                System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    public static void orderCancel(int choice){
        while (true){
            Order selectedOrder = orders.get(choice - 1);
            selectedOrder.displayOrderDetails();
            System.out.print("\nWould you like to cancel the order? (y/n): ");
            String cancelChoice = scanner.next();
            if (cancelChoice.equalsIgnoreCase("y")){
                selectedOrder.requestCancellation();
            }
            else if (cancelChoice.equalsIgnoreCase("n")){
                return;
            }
            else{
                System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    public static void orderEdit(int choice){
        while (true){
            Order selectedOrder = orders.get(choice - 1);
            selectedOrder.displayOrderDetails();
            System.out.println("\nOptions:");
            System.out.println("1. Change order status");
            System.out.println("2. Manage cancellation");
            System.out.println("0. Back");
            int selection = getChoice();
            switch (selection){
                case 1:
                    System.out.println("\nSelect new order status:");
                    System.out.println("1. Processing");
                    System.out.println("2. Shipped");
                    System.out.println("3. Delivered");
                    System.out.println("0. Cancel");

                    int statusChoice = getChoice();
                    switch (statusChoice) {
                        case 1:
                            selectedOrder.setStatus("Processing");
                            break;
                        case 2:
                            selectedOrder.setStatus("Shipped");
                            break;
                        case 3:
                            selectedOrder.setStatus("Delivered");
                            break;
                        case 0:
                            break;
                        default:
                            System.out.println("Invalid status!");
                    }
                    break;
                case 2:
                    cancellationApproval(selectedOrder);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
    
    public static void cancellationApproval(Order order){
        while (true){
            System.out.println("\nOptions:");
            System.out.println("1. Approve cancellation");
            System.out.println("2. Reject cancellation");
            System.out.println("0. Back");
            int choice = getChoice();
            switch (choice){
                case 1:
                    order.approveCancellation();
                    return;
                case 2:
                    order.rejectCancellation();
                    return;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    public static void exit(){
        System.out.println("\nThank you for using our system.");
        System.out.println("Exiting...");
        System.exit(0);
    }
}