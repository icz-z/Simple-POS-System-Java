package com.mycompany.groubprojectlast;

/**
 * Abstract Person class: Base superclass for people in the system.
 * Cannot be instantiated directly; subclasses (such as Customer) extend it.
 */
public abstract class Person {

    // Encapsulated private fields
    private String name;
    private String phone;

    /**
     * Default constructor: initializes name and phone with empty strings.
     */
    public Person() {
        this.name = "";
        this.phone = "";
    }

    /**
     * Parameterized constructor: creates a Person instance while validating name and phone.
     */
    public Person(String name, String phone) {
        setName(name);
        setPhone(phone);
    }

    // ---------- Getters ----------

    /**
     * Getter: returns the person's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Getter: returns the person's phone number.
     */
    public String getPhone() {
        return phone;
    }

    // ---------- Setters with Data Validation ----------

    /**
     * Setter: validates that the name is not null or empty, trims whitespace, and sets it.
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        this.name = name.trim();
    }

    /**
     * Setter: validates that the phone number is not null or empty, trims whitespace, and sets it.
     */
    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone must not be empty");
        }
        this.phone = phone.trim();
    }

    /**
     * Abstract method: requires every subclass of Person to provide its own implementation
     * for returning formatted person details.
     */
    public abstract String getInfo();
}
