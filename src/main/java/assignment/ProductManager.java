package assignment;

import java.util.ArrayList;

public class ProductManager {
    private ArrayList<Product> products;
    
    public ProductManager(){
        this.products = new ArrayList<>();
    }
    
    public void initialiseProduct(Product[] product){
        for (Product p : product) {
            products.add(p);
        }
    }
    
    public void addProduct(Product product){
        products.add(product);
        System.out.println("Product added successfully.");
    }
    
    public void deleteProduct(Product product){
        products.remove(product);
        System.out.println("Product deleted successfully.");
    }
    
    public ArrayList<String> getAllCategory(){
        ArrayList<String> result = new ArrayList<>();
        for (Product p : products){
            String category = p.getCategory();
            if (!result.contains(category)){
                result.add(category);
            }
        }
        return result;
    }
    
    public ArrayList<Product> getProductByCategory(String category){
        ArrayList<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getCategory().equals(category)) {
                result.add(p);
            }
        }
        return result;
    }
    
    public ArrayList<Product> getProductBySearch(String name){
        ArrayList<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getProductName().toLowerCase().contains(name.trim().toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }
}
