package com.example.hms.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import java.util.List;

// Same error format for every failed request
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(int status, String message, List<String> errors, LocalDateTime timestamp) {

    public ErrorResponse(int status, String message) {
        this(status, message, null, LocalDateTime.now());
    }
}
