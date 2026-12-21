package com.example.hms.exception;

// Thrown when the email is already registered (409)
public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
