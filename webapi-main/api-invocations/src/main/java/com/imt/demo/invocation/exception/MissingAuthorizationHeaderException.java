package com.imt.demo.invocation.exception;

public class MissingAuthorizationHeaderException extends Exception {
    public MissingAuthorizationHeaderException() {
        super("Missing Authorization Header");
    }
}
