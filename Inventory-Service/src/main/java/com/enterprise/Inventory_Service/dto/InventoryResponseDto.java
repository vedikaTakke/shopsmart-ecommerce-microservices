package com.enterprise.Inventory_Service.dto;

import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@Builder
public class InventoryResponseDto {
    private Long id;
    private Long productId;
    private int quantity;
    private LocalDateTime created_at;
}
