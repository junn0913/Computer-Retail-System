package assignment;

public class Accessory extends Product {
    protected String color;
    protected boolean isWireless;
    
    public Accessory(String name, double price, int stockQuantity, String color, boolean isWireless){
        super(name, price, stockQuantity);
        this.color = color;
        this.isWireless = isWireless;
    }
    
    public Accessory(Product other){
        super(other);
    }
    
    public String getColor(){
        return color;
    }
    
    public boolean getIsWireless(){
        return isWireless;
    }
    
    public void setColor(String color){
        this.color = color;
        System.out.println("Color updated.");
    }
    
    public void setIsWireless(boolean isWireless){
        this.isWireless = isWireless;
        System.out.println("Wireless capability updated.");
    }
    
    @Override
    public String getCategory(){
        return "Accessory";
    }
    
    @Override
    public String toString(){
        return String.format("%s  %-6s  %-8s", super.toString(), color, isWireless ? "Yes" : "No");
    }
}