package com.imt.monster.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UnauthenticatedException.class)
    public ResponseEntity<ErrorResponse> manageUnauthenticatedException(UnauthenticatedException ex) {
        return ResponseEntity
                .status(401)
                .body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(NotAllowedException.class)
    public ResponseEntity<ErrorResponse> manageNotAllowedException(NotAllowedException ex) {
        return ResponseEntity
                .status(403)
                .body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> manageNotFoundException(NotFoundException ex) {
        return ResponseEntity
                .status(404)
                .body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> manageConflictException(ConflictException ex) {
        return ResponseEntity
                .status(409)
                .body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(MissingAuthorizationHeaderException.class)
    public ResponseEntity<ErrorResponse> manageMissingAuthorizationHeaderException(MissingAuthorizationHeaderException ex) {
        return ResponseEntity
                .status(401)
                .body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(org.springframework.web.bind.MissingRequestHeaderException.class)
    public ResponseEntity<ErrorResponse> manageMissingRequestHeaderException(org.springframework.web.bind.MissingRequestHeaderException ex) {
        return ResponseEntity
                .status(400)
                .body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(MyCustomException.class)
    public ResponseEntity<?> manageMyCustomException(MyCustomException ex) {
        return ResponseEntity
                .status(ex.getStatusCode())
                .body(ex.getErrorMessage());
    }
}
