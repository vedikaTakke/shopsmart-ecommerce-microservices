package com.enterprise.Inventory_Service.exception;

public class InventoryFoundException extends RuntimeException{
    public InventoryFoundException(String message){
        super(message);
    }
}
