package com.enterprise.Inventory_Service.dto;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Data
@RequiredArgsConstructor
public class CreateInventoryDto {
    private Long productId;
    private int quantity;
}
