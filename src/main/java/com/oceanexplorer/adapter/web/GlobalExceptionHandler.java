package com.oceanexplorer.adapter.web;

import com.oceanexplorer.domain.exception.InvalidCommandException;
import com.oceanexplorer.domain.exception.InvalidStartingPositionException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidCommandException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidCommand(InvalidCommandException ex) {
        return buildError(HttpStatus.BAD_REQUEST, "INVALID_COMMAND", ex.getMessage());
    }

    @ExceptionHandler(InvalidStartingPositionException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidStart(InvalidStartingPositionException ex) {
        return buildError(HttpStatus.UNPROCESSABLE_ENTITY, "INVALID_START_POSITION", ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex) {
        return buildError(HttpStatus.BAD_REQUEST, "BAD_REQUEST", ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneric(Exception ex) {
        return buildError(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR", "An unexpected error occurred.");
    }

    private ResponseEntity<Map<String, Object>> buildError(HttpStatus status, String code, String message) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now().toString());
        body.put("status", status.value());
        body.put("error", code);
        body.put("message", message);
        return ResponseEntity.status(status).body(body);
    }
}
