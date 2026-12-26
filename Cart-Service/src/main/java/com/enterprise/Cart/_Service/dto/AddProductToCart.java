package com.enterprise.Cart._Service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
@AllArgsConstructor
public class AddProductToCart {
    private Long productId;
    private Integer quantity;
    private Long userId;
}
