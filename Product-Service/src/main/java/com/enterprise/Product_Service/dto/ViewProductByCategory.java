package com.enterprise.Product_Service.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Getter
@Setter
@Builder
public class ViewProductByCategory {
    private CategoryDto categoryDto;
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String image_url;
    private Boolean active;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    private int quantity;
    private String stockStatus;


    public ViewProductByCategory(CategoryDto categoryDto,
                                 Long id, String name, String description, BigDecimal price, String image_url,
                                 Boolean active, LocalDateTime created_at, LocalDateTime updated_at,int quantity,String stockStatus) {
        this.categoryDto = categoryDto;
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.image_url = image_url;
        this.active = active;
        this.created_at = created_at;
        this.updated_at = updated_at;
        this.quantity=quantity;
        this.stockStatus=stockStatus;
    }
}
