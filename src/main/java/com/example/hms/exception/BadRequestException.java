package com.example.hms.exception;

// Thrown when the request data is not acceptable (400)
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
