package com.mycompany.groubprojectlast;

import java.util.ArrayList;

/**
 * Cart class: Represents the shopping cart that holds selected products
 * and calculates the total amount.
 */
public class Cart {

    private ArrayList<Product> items;
    private double totalAmount;

    /**
     * Default constructor: creates an empty shopping cart and initializes the total amount to zero.
     */
    public Cart() {
        items = new ArrayList<Product>();
        totalAmount = 0.0;
    }

    /**
     * Adds a product to the cart and recalculates the total amount.
     */
    public boolean addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }

        items.add(product);
        calculateTotal();
        return true;
    }

    /**
     * Removes a product from the cart by its index position and updates the total amount.
     */
    public void removeProduct(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IllegalArgumentException("Invalid item position");
        }
        items.remove(index);
        calculateTotal();
    }

    /**
     * Clears all items from the cart and resets the total amount to zero after order completion.
     */
    public void clear() {
        items.clear();
        totalAmount = 0.0;
    }

    /**
     * Calculates and returns the total price of all products currently in the cart.
     */
    public double calculateTotal() {
        totalAmount = 0.0;
        for (int i = 0; i < items.size(); i++) {
            totalAmount = totalAmount + items.get(i).getPrice();
        }
        return totalAmount;
    }

    /**
     * Returns a defensive copy of the cart items list to prevent external modification.
     */
    public ArrayList<Product> getItems() {
        return new ArrayList<Product>(items);
    }

    /**
     * Getter: returns the current total amount of the cart.
     */
    public double getTotalAmount() {
        return totalAmount;
    }

    /**
     * Returns the total number of items currently in the cart.
     */
    public int getItemCount() {
        return items.size();
    }

    /**
     * Checks whether the cart is empty (returns true if it contains no items).
     */
    public boolean isEmpty() {
        if (items.isEmpty())
            return true;
        else {
            return false;
        }
    }
}
