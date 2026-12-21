package com.example.hms.exception;

// Thrown when the email or password is wrong (401)
public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException(String message) {
        super(message);
    }
}
