package com.enterprise.Product_Service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Setter
@Getter
@RequiredArgsConstructor
public class ViewCategoryDto {
    private Long id;
    private String name;
    private String description;
    private Boolean active;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    public ViewCategoryDto(Long id, String name, String description, Boolean active, LocalDateTime created_at, LocalDateTime updated_at) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.active = active;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }
}
