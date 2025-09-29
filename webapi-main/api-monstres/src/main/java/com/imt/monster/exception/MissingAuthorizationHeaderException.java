package com.imt.monster.exception;

public class MissingAuthorizationHeaderException extends Exception {
    public MissingAuthorizationHeaderException() {
        super("Missing Authorization Header");
    }
}
