package com.imt.demo.exception;

public class InvalidCredentialException extends RuntimeException {

    public InvalidCredentialException() {
        super("Invalid Credential");
    }
}
