package com.enterprise.Inventory_Service.exception;

public class InventoryNotFoundException extends RuntimeException{
    public InventoryNotFoundException(String message ){
        super(message);
    }
}
