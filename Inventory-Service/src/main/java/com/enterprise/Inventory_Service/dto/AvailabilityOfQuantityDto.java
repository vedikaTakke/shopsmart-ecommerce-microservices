package com.enterprise.Inventory_Service.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class AvailabilityOfQuantityDto {
    private Long productId;
    private int requestedQuantity;
    private int availableQuantity;
    private String available;


}
