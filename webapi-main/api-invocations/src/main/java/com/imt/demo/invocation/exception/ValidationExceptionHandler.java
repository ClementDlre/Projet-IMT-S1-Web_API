package com.imt.demo.invocation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ValidationExceptionHandler {
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Invalid request body");
        error.put("message", ex.getMostSpecificCause().getMessage());
        return error;
    }

    @ExceptionHandler(org.springframework.dao.DuplicateKeyException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<Map<String, Object>> handleDuplicateKeyException(org.springframework.dao.DuplicateKeyException ex) {
        // Extract relevant error message
        String detailedMessage = ex.getMostSpecificCause().getMessage();

        // Parse the duplicate key field and value from the detailed message (optional)
        String duplicateKeyInfo = detailedMessage.contains("dup key:") ?
                detailedMessage.substring(detailedMessage.indexOf("dup key:") + 9) :
                "unknown";

        // Create structured JSON response
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("timestamp", System.currentTimeMillis());
        errorResponse.put("status", HttpStatus.CONFLICT.value());
        errorResponse.put("error", "Duplicate Key");
        errorResponse.put("message", "Duplicate value for a unique field.");
        errorResponse.put("details", duplicateKeyInfo);
        errorResponse.put("path", "/authentication/signup");

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

}
