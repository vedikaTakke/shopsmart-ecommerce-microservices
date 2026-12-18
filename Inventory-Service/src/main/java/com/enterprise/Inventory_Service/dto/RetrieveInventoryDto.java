package com.enterprise.Inventory_Service.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class RetrieveInventoryDto {
    private Long productId;
    private  int quantity;
    private String stockStatus;

}
