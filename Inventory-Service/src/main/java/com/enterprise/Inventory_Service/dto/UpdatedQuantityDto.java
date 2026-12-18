package com.enterprise.Inventory_Service.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Builder
public class UpdatedQuantityDto {
    private Long id;
    private Long productId;
    private int quantity;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
}
