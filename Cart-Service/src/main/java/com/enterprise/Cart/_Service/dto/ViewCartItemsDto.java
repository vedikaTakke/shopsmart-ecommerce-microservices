package com.enterprise.Cart._Service.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Setter
@Getter

@Builder
public class ViewCartItemsDto {
    private Long cartId;
    private List<ViewProductResponseDto> items;
    private BigDecimal totalAmount;


}
