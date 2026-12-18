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
@RequiredArgsConstructor
@Setter
@Getter
public class UpdateProductDto {
    // such as name, description, price, category ID and image URL.
    private String name;
    private String description;
    private BigDecimal price;
    private Long categoryId;
    private String image_url;
    private LocalDateTime updated_at;
}
