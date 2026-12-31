package app;
import java.util.Scanner;

interface Discountable{
    double applyDiscount(double totalAmount);
}

abstract class Product{
    private String productName;
    private int price;
    int availableStock;

    Product(String productName, int price, int availableStock){
        this.productName = productName;
        setPrice(price);
        setAvailableStock(availableStock);
    }
    // Setter
    public void setPrice(int price){
        if (price > 0) {
            this.price = price;
        } else{
            throw new IllegalArgumentException("Price Could not be Negative Or Zero.");
        }
    }
    public void setAvailableStock(int availableStock) {
        if (availableStock < 0) {
            throw new IllegalArgumentException("Stock Quantity Can't be negative.");
        } else {
            this.availableStock = availableStock;
        }
    }

    //getter
    public void getProductName(String productName) {
        System.out.println("Product Name : " + productName);
    }
    public void getPrice(int price){
        System.out.println("Your Product Price : " + price);
    }
    public void getAvailableStock(int availableStock){
        System.out.println("Your Total Stock : " + availableStock);
    }

    public void reduceStock(int qty){
        if (qty <= 0 && qty > availableStock) {
            throw new IllegalArgumentException("Please Enter Valid Quantity.");
        } else {
            availableStock -= qty;
        }
    }

    abstract void showDetails();
}

// Products 
 class Electronics extends Product{
    private int warranty;

    Electronics(int warranty, String productName, int price, int availableStock){
        super(productName, price, availableStock);
        setWarranty(warranty);
    }

    public void setWarranty(int Warranty) {
        warranty = Warranty;
    }

    @Override
    public void showDetails(){
        System.out.println("Product Name : " + getProductName());
        System.out.println("Product Warranty : " + warranty);
        System.out.println("Price : " + getPrice());
        System.out.println("Available Stock : " + getAvailableStock());
    }
 }

 class Clothing extends Product{
    private String size;

    Clothing(String productName, int price, int availableStock, String size){
        super(productName, price, availableStock);
        this.size = size;
    }

    @Override
    public void showDetails(){
        System.out.println("Product Name : " + getProductName());
        System.out.println("Product size : " + size);
        System.out.println("Price : " + getPrice());
        System.out.println("Available Stock : " + getAvailableStock());
    }
 }

 class Order implements Discountable{
    double discountedAmount;
    double totalPrice;
    @Override
    public double applyDiscount(double totalAmount) {
        if (totalAmount >= 2000) {
            discountedAmount = totalAmount * (0.90);
        } else {
            discountedAmount = totalAmount;
        }

        return discountedAmount;
    }

    void placeOrder(Product p, int qty){
        p.reduceStock(qty);
        totalPrice = p.getPrice() * qty;
        applyDiscount(totalPrice);
        p.showDetails();
    }
 }

public class EcommerceApp {
    public static void main(String[] args) {
            Electronics e1 = new Electronics(5, "HP Laptop", 56000, 100);
            Clothing c1 = new Clothing("Google Hoodie", 1800, 7, "M");

            Product[] catalog = {
                e1.showDetails(),
                c1.showDetails()
            };

            for(int i=0; i<catalog.length; i++){
                catalog[i].showDetails();
            }

            try {
                e1.setAvailableStock();
            } catch (Exception e) {
                // TODO: handle exception
            }
    }
}
