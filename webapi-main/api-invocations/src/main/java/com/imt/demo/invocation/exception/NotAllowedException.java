package com.imt.demo.invocation.exception;

public class NotAllowedException extends RuntimeException {

    public NotAllowedException() {
        super("Not allowed");
    }
}
