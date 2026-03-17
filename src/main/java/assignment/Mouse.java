package assignment;

public class Mouse extends Accessory {
    public Mouse(String name, double price, int stockQuantity, String color, boolean isWireless) {
        super(name, price, stockQuantity, color, isWireless);
    }
    
    public Mouse(Product other){
        super(other);
    }
    
    @Override
    public String getCategory(){
        return "Mouse";
    }
}