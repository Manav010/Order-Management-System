package com.manavcodes.product_service.exception;

public class duplicateProductSkuException extends  RuntimeException{
    public duplicateProductSkuException(String message) {
        super(message);
    }
}
