package com.imt.demo.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice(basePackages = {"com.imt.demo.controller"})
public class GlobalExceptionHandler {
    
    @ExceptionHandler(UnauthenticatedException.class)
    public ResponseEntity<ErrorResponse> manageUnauthenticatedException(UnauthenticatedException exception) {
        return ResponseEntity.status(401).body(new ErrorResponse(exception.getMessage()));
    }

    @ExceptionHandler(ExpiredTokenException.class)
    public ResponseEntity<ErrorResponse> manageExpiredTokenException(ExpiredTokenException exception) {
        return ResponseEntity.status(401).body(new ErrorResponse(exception.getMessage()));
    }

    @ExceptionHandler(MissingAuthorizationHeaderException.class)
    public ResponseEntity<ErrorResponse> manageMissingAuthorizationHeaderException(MissingAuthorizationHeaderException exception) {
        return ResponseEntity.status(401).body(new ErrorResponse(exception.getMessage()));
    }
}
