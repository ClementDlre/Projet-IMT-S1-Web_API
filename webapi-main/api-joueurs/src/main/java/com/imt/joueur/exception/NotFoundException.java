package com.imt.joueur.exception;

public class NotFoundException  extends RuntimeException {

    public NotFoundException() {
        super("Not found");
    }
}
