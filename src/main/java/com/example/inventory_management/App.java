
package com.example.inventory_management;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Product class
class Product {

    private final String id;
    private final String name;
    private final BigDecimal price;
    private int quantity;

    public Product(String id, String name,
                   BigDecimal price, int quantity) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Product ID is required");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }

        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Invalid product price");
        }

        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }

        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException(
                "Quantity cannot be negative"
            );
        }

        this.quantity = quantity;
    }
}


// Inventory Service class
class InventoryService {

    private final Map<String, Product> inventory =
            new LinkedHashMap<>();

    // Add a new product
    public void addProduct(Product product) {

        if (product == null) {
            throw new IllegalArgumentException(
                "Product cannot be null"
            );
        }

        if (inventory.containsKey(product.getId())) {
            throw new IllegalArgumentException(
                "Product already exists"
            );
        }

        inventory.put(product.getId(), product);
    }

    // Retrieve product using ID
    public Product getProduct(String productId) {

        Product product = inventory.get(productId);

        if (product == null) {
            throw new IllegalArgumentException(
                "Product not found"
            );
        }

        return product;
    }

    // Update available stock
    public void updateStock(String productId, int quantity) {

        if (quantity < 0) {
            throw new IllegalArgumentException(
                "Stock cannot be negative"
            );
        }

        Product product = getProduct(productId);
        product.setQuantity(quantity);
    }

    // Sell products and reduce stock
    public void sellProduct(String productId, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Sale quantity must be positive"
            );
        }

        Product product = getProduct(productId);

        if (product.getQuantity() < quantity) {
            throw new IllegalStateException(
                "Insufficient stock"
            );
        }

        product.setQuantity(
            product.getQuantity() - quantity
        );
    }

    // Find products with low stock
    public List<Product> getLowStockProducts(int threshold) {

        if (threshold < 0) {
            throw new IllegalArgumentException(
                "Threshold cannot be negative"
            );
        }

        List<Product> lowStock = new ArrayList<>();

        for (Product product : inventory.values()) {

            if (product.getQuantity() <= threshold) {
                lowStock.add(product);
            }
        }

        return lowStock;
    }

    // Calculate total inventory value
    public BigDecimal calculateTotalInventoryValue() {

        BigDecimal total = BigDecimal.ZERO;

        for (Product product : inventory.values()) {

            BigDecimal value = product.getPrice().multiply(
                BigDecimal.valueOf(product.getQuantity())
            );

            total = total.add(value);
        }

        return total;
    }
}


// Main Application
public class App {

    public static void main(String[] args) {

        InventoryService service = new InventoryService();

        // Adding products
        service.addProduct(
            new Product("P101", "Laptop",
                new BigDecimal("55000.00"), 10)
        );

        service.addProduct(
            new Product("P102", "Keyboard",
                new BigDecimal("1200.00"), 20)
        );

        service.addProduct(
            new Product("P103", "Mouse",
                new BigDecimal("600.00"), 5)
        );

        // Selling two keyboards
        service.sellProduct("P102", 2);

        // Display inventory details
        System.out.println("==================================");
        System.out.println("   INVENTORY MANAGEMENT SYSTEM");
        System.out.println("==================================");

        System.out.println(
            "Laptop Stock   : " +
            service.getProduct("P101").getQuantity()
        );

        System.out.println(
            "Keyboard Stock : " +
            service.getProduct("P102").getQuantity()
        );

        System.out.println(
            "Mouse Stock    : " +
            service.getProduct("P103").getQuantity()
        );

        System.out.println("----------------------------------");

        System.out.println(
            "Total Inventory Value : Rs. " +
            service.calculateTotalInventoryValue()
        );

        System.out.println(
            "Low Stock Products    : " +
            service.getLowStockProducts(5).size()
        );

        System.out.println("----------------------------------");
        System.out.println("Application executed successfully!");
    }
}
