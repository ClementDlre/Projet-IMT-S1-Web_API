package com.imt.monster.exception;

public class MyCustomException extends RuntimeException {
    private int statusCode;
    private String errorMessage;

    public MyCustomException(int statusCode, String errorMessage) {
        super(errorMessage);
        this.statusCode = statusCode;
        this.errorMessage = errorMessage;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
