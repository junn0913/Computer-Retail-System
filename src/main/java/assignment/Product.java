package assignment;

public abstract class Product {
    protected String productName;
    protected double price;
    protected int stockQuantity;

    public Product(String name, double price, int stockQuantity) {
        productName = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }
    
    public Product(Product other) {
        this.productName = other.productName;
        this.price = other.price;
    }
    
    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }
    
    public int getStockQuantity(){
        return stockQuantity;
    }
    
    public void setProductName(String name){
        productName = name;
        System.out.println("Name updated.");
    }
    
    public void setPrice(double price){
        this.price = price;
        System.out.println("Price updated.");
    }
    
    public void setStockQuantity(int quantity){
        this.stockQuantity = quantity;
        System.out.println("Quantity updated.");
    }
    
    public void deductStockQuantity(int quantity){
        stockQuantity -= quantity;
    }
    
    public void increaseStockQuantity(int quantity){
        stockQuantity += quantity;
    }
    
    public abstract String getCategory();
    
    public String toString(){
        return String.format("%-20s  RM %7.2f  %2d  ", productName, price, stockQuantity);
    }
    
    public String searchDetail(){
        return String.format("%-20s  RM %7.2f  %2d  ", productName, price, stockQuantity);
    }
}
