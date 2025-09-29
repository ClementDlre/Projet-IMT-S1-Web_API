package com.imt.joueur.exception;

public class PlayerDoNotExistException extends RuntimeException {

    public PlayerDoNotExistException() {
        super("Player do not exist");
    }
}
