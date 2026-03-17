package assignment;

public class Cart {
    private CartItem[] items;
    private Payment payment;
    private int itemCount;
    private double total;
    private static final int MAXITEM = 5;
    
    public Cart(){
        this.items = new CartItem[MAXITEM];
        this.itemCount = 0;
        this.total = 0;
    }

    public CartItem[] getCartItem(){
        return items;
    }
    
    public int getItemCount(){
        return itemCount;
    }
    
    public double getTotal(){
        total = 0;
        for (int i = 0; i < itemCount; i++){
            total += items[i].getTotalPrice();
        }
        return total;
    }
    
    public boolean isFull(){
        if (itemCount >= MAXITEM){
            System.out.println("Cart is full.");
            return true;
        }
        return false;
    }
    
    public void addItem(Product product, int quantity){
        if (itemCount < MAXITEM){
            this.items[itemCount] = new CartItem(product, quantity);
            itemCount++;
            product.deductStockQuantity(quantity);
            System.out.printf("%s %s(s) added into your cart.\n", quantity, product.getProductName());
        }
        else{
            System.out.println("Cart is full.");
        }
    }
    
    public void addItem(Product product, int quantity, boolean alreadyInCart){
        for (CartItem item : items){
            if (item.getProduct().equals(product)){
                item.setQuantity(quantity + item.getQuantity());
                product.deductStockQuantity(quantity);
                System.out.printf("%s's quantity has updated to %s.\n", product.getProductName(), item.getQuantity());
                return;
            }
        }
    }
    
    public void removeItem(Product product){
        for (int i = 0; i < itemCount; i++){
            if (items[i].getProduct().equals(product)){
                items[i].getProduct().increaseStockQuantity(items[i].getQuantity());
                for (int j = i; j < itemCount - 1; j++){
                    items[j] = items[j + 1];
                }
                items[itemCount - 1] = null;
                itemCount--;
                System.out.println("Item removed from cart.");
                return;
            }
        }
    }
    
    public void adjustQuantity(Product product, int quantity){
        for (int i = 0; i < itemCount; i++){
            if (items[i].getProduct().equals(product)){
                if (quantity > 0 && quantity <= (items[i].getProduct().getStockQuantity() + items[i].getQuantity())){
                    if (quantity < items[i].getQuantity()){
                        items[i].getProduct().increaseStockQuantity(items[i].getQuantity() - quantity);
                    }
                    else if (quantity > items[i].getQuantity()){
                        items[i].getProduct().deductStockQuantity(quantity - items[i].getQuantity());
                    }
                    items[i].setQuantity(quantity);
                    System.out.println(items[i].getProduct().getProductName() + "'s quantity has updated to " + items[i].getQuantity() + ".");
                    return;
                }
                else{
                    System.out.println("Invalid quantity!");
                    return;
                }
            }
        }
    }
    
    public void clearCart(){
        for (int i = 0; i < itemCount; i++) {
            items[i] = null;
        }
        itemCount = 0;
        System.out.println("Your cart is clear!");
    }
    
    public void displayCart(){
        if (itemCount != 0){
            for (int i = 0; i < itemCount; i++){
                System.out.println((i + 1) + ". " + items[i]);
            }
            System.out.printf("Total = RM %.2f\n", getTotal());
        }
        else{
            System.out.println("Your cart is empty!");
        }
    }
    
    public CartItem[] getCartItemCopy() {
        CartItem[] copy = new CartItem[itemCount];
        Product product = null;
        for (int i = 0; i < itemCount; i++) {
            switch (items[i].getProduct().getCategory()){
                case "Laptop":
                    product = new Laptop(items[i].getProduct());
                    break;
                case "Keyboard":
                    product = new Keyboard(items[i].getProduct());
                    break;
                case "Headphone":
                    product = new Headphone(items[i].getProduct());
                    break;
                case "Mouse":
                    product = new Mouse(items[i].getProduct());
                    break;
            }
            int quantity = items[i].getQuantity();
            copy[i] = new CartItem(product, quantity);
        }
        return copy;
    }
}