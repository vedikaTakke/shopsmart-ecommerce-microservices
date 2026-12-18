package com.enterprise.Product_Service.dto;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Data
@Setter
@Getter
@RequiredArgsConstructor
public class ViewProductDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Long categoryId;
    private String categoryName;
    private String image_url;

    public ViewProductDto(Long id, String name, String description, BigDecimal price, Long categoryId, String categoryName, String image_url) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.image_url = image_url;
    }
}
