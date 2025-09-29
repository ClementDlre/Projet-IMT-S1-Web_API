package com.imt.monster.exception;

public class NotFoundException  extends RuntimeException {

    public NotFoundException() {
        super("Not found");
    }
}
