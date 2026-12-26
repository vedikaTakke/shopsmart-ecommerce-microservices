package com.enterprise.Cart._Service.exception;

public class CartNotFoundException extends RuntimeException{
    public CartNotFoundException (String message){
        super(message);
    }
}
