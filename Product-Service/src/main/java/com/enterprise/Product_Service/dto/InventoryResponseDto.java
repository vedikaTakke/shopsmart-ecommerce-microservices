package com.enterprise.Product_Service.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter

public class InventoryResponseDto {
    private Long productId;
    private int quantity;
    private String  stockStatus;

    public InventoryResponseDto(String stockStatus, int quantity) {
        this.stockStatus = stockStatus;
        this.quantity = quantity;
    }
}
