package com.mycompany.groubprojectlast;

/**
 * InvalidInputException class: Custom checked exception for the project.
 * Thrown when the user enters invalid data (such as an empty customer name
 * or a phone number that does not start with 05).
 */
public class InvalidInputException extends Exception {

    /**
     * Default constructor: passes a general validation error message to the Exception superclass.
     */
    public InvalidInputException() {
        super("البيانات المدخلة غير صحيحة");
    }

    /**
     * Parameterized constructor: passes a custom error message to the Exception superclass.
     */
    public InvalidInputException(String message) {
        super(message);
    }
}
