package com.imt.demo.exception;

public class ExpiredTokenException extends RuntimeException {

    public ExpiredTokenException() {
        super("Expired token");
    }
}
