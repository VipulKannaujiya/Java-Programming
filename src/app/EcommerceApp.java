package app;

interface Discountable {
    double applyDiscount(double totalAmount);
}

abstract class Product {
    private String productName;
    private int price;
    private int availableStock;

    Product(String productName, int price, int availableStock) {
        this.productName = productName;
        setPrice(price);
        setAvailableStock(availableStock);
    }

    // Setters
    public void setPrice(int price) {
        if (price > 0) {
            this.price = price;
        } else {
            throw new IllegalArgumentException("Price could not be negative or zero.");
        }
    }

    public void setAvailableStock(int availableStock) {
        if (availableStock < 0) {
            throw new IllegalArgumentException("Stock quantity can't be negative.");
        } else {
            this.availableStock = availableStock;
        }
    }

    // Getters (ab yeh values return karenge)
    public String getProductName() {
        return productName;
    }

    public int getPrice() {
        return price;
    }

    public int getAvailableStock() {
        return availableStock;
    }

    public void reduceStock(int qty) {
        if (qty <= 0 || qty > availableStock) {
            throw new IllegalArgumentException("Please enter valid quantity.");
        } else {
            availableStock -= qty;
        }
    }

    abstract void showDetails();
}

class Electronics extends Product {
    private int warranty;

    Electronics(int warranty, String productName, int price, int availableStock) {
        super(productName, price, availableStock);
        setWarranty(warranty);
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }

    @Override
    public void showDetails() {
        System.out.println("Product Name : " + getProductName());
        System.out.println("Product Warranty : " + warranty + " years");
        System.out.println("Price : Rs. " + getPrice());
        System.out.println("Available Stock : " + getAvailableStock());
        System.out.println("--------------------------------");
    }
}

class Clothing extends Product {
    private String size;

    Clothing(String productName, int price, int availableStock, String size) {
        super(productName, price, availableStock);
        this.size = size;
    }

    @Override
    public void showDetails() {
        System.out.println("Product Name : " + getProductName());
        System.out.println("Product Size : " + size);
        System.out.println("Price : Rs. " + getPrice());
        System.out.println("Available Stock : " + getAvailableStock());
        System.out.println("--------------------------------");
    }
}

class Order implements Discountable {
    double discountedAmount;
    double totalPrice;

    @Override
    public double applyDiscount(double totalAmount) {
        if (totalAmount >= 2000) {
            discountedAmount = totalAmount * 0.90;
        } else {
            discountedAmount = totalAmount;
        }
        return discountedAmount;
    }

    void placeOrder(Product p, int qty) {
        p.reduceStock(qty);
        totalPrice = p.getPrice() * qty;
        double finalAmount = applyDiscount(totalPrice);

        System.out.println("=== Order Placed Successfully ===");
        System.out.println("Quantity : " + qty);
        System.out.println("Total Price : Rs. " + totalPrice);
        System.out.println("Final Amount (after discount) : Rs. " + finalAmount);
        System.out.println("Updated Stock Details:");
        p.showDetails();
    }
}

public class EcommerceApp {
    public static void main(String[] args) {
        Electronics e1 = new Electronics(5, "HP Laptop", 56000, 100);
        Clothing c1 = new Clothing("Google Hoodie", 1800, 7, "M");

        // Array mein objects rakhte hain, method calls nahi
        Product[] catalog = { e1, c1 };

        System.out.println("=== Product Catalog ===");
        for (int i = 0; i < catalog.length; i++) {
            catalog[i].showDetails();
        }

        Order order = new Order();
        try {
            order.placeOrder(e1, 1);
            order.placeOrder(c1, 2);
            // Invalid stock test
            e1.setAvailableStock(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}