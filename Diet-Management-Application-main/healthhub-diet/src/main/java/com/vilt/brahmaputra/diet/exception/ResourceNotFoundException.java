package com.vilt.brahmaputra.diet.exception;


// Custom exception that extends RuntimeException
public class ResourceNotFoundException extends RuntimeException {

    // Constructor that accepts a custom error message
    public ResourceNotFoundException(String message) {
        super(message); // Passes message to parent RuntimeException

    }
}
