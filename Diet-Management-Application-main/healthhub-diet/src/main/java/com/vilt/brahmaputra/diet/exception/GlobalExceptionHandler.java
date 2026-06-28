package com.vilt.brahmaputra.diet.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;


@ControllerAdvice 
//Marks this class as a centralized exception handler for all controllers.
public class GlobalExceptionHandler {

    // Handle custom "Resource Not Found" exceptions
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFound(ResourceNotFoundException ex, WebRequest request) {
        // Build a custom ApiError response
        ApiError error = new ApiError(
                LocalDateTime.now(),        // When the error happened
                ex.getMessage(),            // The error message (e.g., "Food item not found")
                request.getDescription(false) // Extra request details (like URI)
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND); // Return 404
    }

    // Handle all other exceptions (generic fallback)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGlobalException(Exception ex, WebRequest request) {
        ApiError error = new ApiError(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR); // Return 500


    }
}
