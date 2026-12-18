package com.enterprise.Inventory_Service.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class DeductStockDto {
    private Long productId;
    private int deductedQuantity;
    private int remainingQuantity;
    private String stockStatus;

}
