package com.enterprise.Product_Service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Setter
@Getter
@RequiredArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Product name is required")
    @Size(max = 150, message = "Name cannot exceed 150 characters")
    private String name;
    @NotBlank(message = "Product description is required")
    private String description;
    @Digits(integer = 8, fraction = 2,
            message = "Amount must have up to 8 integer digits and 2 decimal places")
    private BigDecimal price;
    @Size(max = 100, message = "Image URL cannot exceed 100 characters")
    private String image_url;
    private Boolean active;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    public Product( String name, String description, BigDecimal price,
                   String image_url, Boolean active, LocalDateTime created_at, LocalDateTime updated_at,Category category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.image_url = image_url;
        this.active = active;
        this.created_at = created_at;
        this.updated_at = updated_at;
        this.category = category;
    }



    //Relationship
    @ManyToOne
    @JoinColumn(name = "category_Id")
    private Category category;
}
