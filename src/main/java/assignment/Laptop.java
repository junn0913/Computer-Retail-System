package assignment;

public class Laptop extends Product {
    private int ram;
    private int storage;
    
    public Laptop(String name, double price, int stockQuantity, int ram, int storage){
        super(name, price, stockQuantity);
        this.ram = ram;
        this.storage = storage;
    }
    
    public Laptop(Product other){
        super(other);
    }
    
    public int getRam(){
        return ram;
    }
    
    public int getStorage(){
        return storage;
    }
    
    public void setRam(int ram){
        this.ram = ram;
        System.out.println("RAM updated.");
    }
    
    public void setStorage(int storage){
        this.storage = storage;
        System.out.println("Storage size updated.");
    }
    
    @Override
    public String getCategory(){
        return "Laptop";
    }
    
    @Override
    public String toString(){
        return String.format("%s  %-2sGB  %-4sGB", super.toString(), ram, storage);
    }
}
