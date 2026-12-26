package com.enterprise.Cart._Service.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ViewProductResponseDto {
    private Long id;
    private String name;
    private int quantity;
    private BigDecimal price;
    private String stockStatus;
    private BigDecimal lineSubtotal;


}
