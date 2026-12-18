package com.enterprise.Product_Service.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Getter
@Setter
@RequiredArgsConstructor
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


    public ViewProductByCategory(CategoryDto categoryDto,
                                 Long id, String name, String description, BigDecimal price, String image_url, Boolean active, LocalDateTime created_at, LocalDateTime updated_at) {
        this.categoryDto = categoryDto;
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.image_url = image_url;
        this.active = active;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }
}
