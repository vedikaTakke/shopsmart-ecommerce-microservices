package com.enterprise.Product_Service.dto;

import com.enterprise.Product_Service.entity.Category;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Setter
@Getter
@RequiredArgsConstructor
public class ViewProductByIdDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String image_url;
    private Boolean active;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    private CategoryDto category;
    private Integer quantity;
    private String stockStatus;

    public ViewProductByIdDto(Long id, String name, String description, BigDecimal price, String image_url, Boolean active,
                              LocalDateTime created_at, LocalDateTime updated_at, CategoryDto category,Integer quantity,String stockStatus) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.image_url = image_url;
        this.active = active;
        this.created_at = created_at;
        this.updated_at = updated_at;
        this.category = category;
        this.quantity=quantity;
        this.stockStatus=stockStatus;
    }
}
