package com.manavcodes.userservice.exception;

public class DuplicateEmailExcaption extends RuntimeException{

    public DuplicateEmailExcaption(String message) {
        super(message);
    }
}
