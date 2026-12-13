package com.mycompany.groubprojectlast;

/**
 * Customer class: Inherits from Person (inheritance).
 * Inherits name and phone from the superclass and adds customerId.
 */
public class Customer extends Person {

    private int customerId;

    /**
     * Default constructor: creates a Customer object with empty default values and customerId set to 0.
     */
    public Customer() {
        super();
        this.customerId = 0;
    }

    /**
     * Constructor without ID: used when creating a new customer before saving to the database,
     * where the ID is auto-generated.
     */
    public Customer(String name, String phone) {
        super(name, phone);
        this.customerId = 0;
    }

    /**
     * Full parameterized constructor: used when reading an existing customer record
     * with all fields from the database.
     */
    public Customer(int customerId, String name, String phone) {
        super(name, phone);
        this.customerId = customerId;
    }

    /**
     * Getter: returns the customer's unique ID.
     */
    public int getCustomerId() {
        return customerId;
    }

    /**
     * Setter: updates the customer's unique ID.
     */
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    /**
     * Overrides the abstract getInfo() method from Person to return full customer details
     * (ID, name, and phone number).
     */
    @Override
    public String getInfo() {
        return "Customer #" + customerId + " - " + getName() + " - " + getPhone();
    }
}
