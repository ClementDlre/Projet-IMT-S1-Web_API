package com.imt.joueur.exception;

public class MissingAuthorizationHeaderException extends Exception {
    public MissingAuthorizationHeaderException() {
        super("Missing Authorization Header");
    }
}
