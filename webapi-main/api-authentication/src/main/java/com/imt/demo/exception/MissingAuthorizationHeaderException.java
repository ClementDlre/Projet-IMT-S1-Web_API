package com.imt.demo.exception;

public class MissingAuthorizationHeaderException extends Exception {
    public MissingAuthorizationHeaderException() {
        super("Missing Authorization Header");
    }
}
