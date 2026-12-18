package com.enterprise.Product_Service.exception;

public class DuplicateRequestException extends RuntimeException{
    public DuplicateRequestException (String message){
        super(message);
    }
}
