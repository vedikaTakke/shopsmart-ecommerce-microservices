package com.enterprise.Product_Service.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@Data
@RequiredArgsConstructor
@Getter
@Setter
public class AddProductDto {
    @NotBlank(message = "Product name is required")
    @Size(max = 150, message = "Name cannot exceed 150 characters")
    private String name;
    @NotBlank(message = "Product description is required")
    private String description;
    @Digits(integer = 8, fraction = 2,
            message = "Amount must have up to 8 integer digits and 2 decimal places")
    private BigDecimal price;
    private Long categoryId;
    @Size(max = 100, message = "Image URL cannot exceed 100 characters")
    private String image_url;


}
