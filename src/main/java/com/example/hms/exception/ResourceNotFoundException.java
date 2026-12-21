package com.example.hms.exception;

// Thrown when a record with the given id does not exist (404)
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
