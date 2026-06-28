package com.vilt.brahmaputra.diet.exception;

import java.time.LocalDateTime;

public class ApiError {


    // Timestamp when the error occurred
    private LocalDateTime timestamp;

    // Human-readable error message
    private String message;

    // Extra details (like request path or validation info)
    private String details;

    // Constructor to initialize all fields

  
    public ApiError(LocalDateTime timestamp, String message, String details) {
        this.timestamp = timestamp;
        this.message = message;
        this.details = details;
    }


    // Getters (No setters → makes error object immutable after creation)


    public LocalDateTime getTimestamp() { return timestamp; }
    public String getMessage() { return message; }
    public String getDetails() { return details; }
}
