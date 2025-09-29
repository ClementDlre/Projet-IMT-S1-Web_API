package com.imt.demo.invocation.exception;

public class NotFoundException  extends RuntimeException {

    public NotFoundException() {
        super("Not found");
    }
}
