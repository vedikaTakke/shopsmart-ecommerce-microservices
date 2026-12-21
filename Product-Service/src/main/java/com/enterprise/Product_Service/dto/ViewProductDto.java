package com.enterprise.Product_Service.dto;

import lombok.*;

import java.math.BigDecimal;

@Builder
@Setter
@Getter

public class ViewProductDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Long categoryId;
    private String categoryName;
    private String image_url;
    private int quantity;
    private String  stockStatus;

    public ViewProductDto(Long id, String name, String description, BigDecimal price, Long categoryId, String categoryName, String image_url,int quantity,String stockStatus) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.image_url = image_url;
        this.quantity=quantity;
        this.stockStatus=stockStatus;
    }
}
