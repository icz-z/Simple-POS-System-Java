package com.mycompany.groubprojectlast;

/**
 * Product class: Represents a single product in the store system.
 */
public class Product {

    private int productId;
    private String productName;
    private double price;
    private String imagePath;

    /**
     * Default constructor: initializes product fields with default values
     * (ID 0, empty name, price 0.0, and empty image path).
     */
    public Product() {
        this.productId = 0;
        this.productName = "";
        this.price = 0.0;
        this.imagePath = ("");
    }

    /**
     * Parameterized constructor: creates a Product instance with full details
     * while validating the product name and price.
     */
    public Product(int productId, String productName, double price, String imagePath) {
        this.productId = productId;
        setProductName(productName);
        setPrice(price);
        this.imagePath = imagePath;
    }

    // ---------- Getters ----------

    /**
     * Getter: returns the product's unique ID.
     */
    public int getProductId() {
        return productId;
    }

    /**
     * Getter: returns the product's name.
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Getter: returns the product's price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Getter: returns the product image filename or path.
     */
    public String getImagePath() {
        return imagePath;
    }

    // ---------- Setters with Data Validation ----------

    /**
     * Setter: updates the product's unique ID.
     */
    public void setProductId(int productId) {
        this.productId = productId;
    }

    /**
     * Setter: validates that the product name is non-empty and saves it.
     */
    public void setProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name must not be empty");
        }
        this.productName = productName.trim();
    }

    /**
     * Setter: validates that the product price is non-negative and saves it.
     */
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price must not be negative");
        }
        this.price = price;
    }

    /**
     * Setter: updates the product image filename or path.
     */
    public void setImagePath(String imagePath) { 
        this.imagePath = imagePath; 
    }

    /**
     * Returns a string representation of the product containing its name and price.
     */
    @Override
    public String toString() {
        return productName + " - " + price;
    }
}
