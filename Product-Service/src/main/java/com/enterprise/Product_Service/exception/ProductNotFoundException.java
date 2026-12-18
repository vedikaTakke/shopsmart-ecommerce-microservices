package com.enterprise.Product_Service.exception;

public class ProductNotFoundException extends RuntimeException{
    public ProductNotFoundException (String message){
        super(message);
    }
}
