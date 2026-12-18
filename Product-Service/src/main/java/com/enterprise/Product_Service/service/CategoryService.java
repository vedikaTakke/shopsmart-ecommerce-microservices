package com.enterprise.Product_Service.service;

import com.enterprise.Product_Service.dto.AddCategoryDto;
import com.enterprise.Product_Service.dto.UpdateCategoryDto;
import com.enterprise.Product_Service.dto.ViewCategoryDto;
import jakarta.validation.Valid;

import java.util.List;

public interface CategoryService {



    AddCategoryDto addCategory(@Valid AddCategoryDto addCategoryDto);


    List<ViewCategoryDto> retrieveAllCategories();

    ViewCategoryDto categoryByID(Long id);

    UpdateCategoryDto updateCategory(Long id ,@Valid  UpdateCategoryDto updateCategoryDto);

    void deleteCategory(Long id);
}
