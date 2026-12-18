package com.enterprise.Product_Service.service;

import com.enterprise.Product_Service.dto.AddCategoryDto;
import com.enterprise.Product_Service.dto.UpdateCategoryDto;
import com.enterprise.Product_Service.dto.ViewCategoryDto;
import com.enterprise.Product_Service.entity.Category;
import com.enterprise.Product_Service.entity.Product;
import com.enterprise.Product_Service.exception.CategoryNotFoundException;
import com.enterprise.Product_Service.exception.DuplicateRequestException;
import com.enterprise.Product_Service.repo.CategoryRepo;
;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static java.lang.Boolean.TRUE;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepo categoryRepo;
    private final ModelMapper modelMapper;

    @Override
    public AddCategoryDto addCategory(AddCategoryDto addCategoryDto) {
        Category categoryExist = categoryRepo.findByName(addCategoryDto.getName());
        if (categoryExist == null) {
            Category newCategory = modelMapper.map(addCategoryDto, Category.class);
            Category category = new Category(
                    newCategory.getName(), newCategory.getDescription(), TRUE, LocalDateTime.now(), null);
            categoryRepo.save(category);
            return modelMapper.map(category, AddCategoryDto.class);
        }
        throw new CategoryNotFoundException("Duplicate Category name");
    }

    @Override
    public List<ViewCategoryDto> retrieveAllCategories() {
        List<Category> AllCategory = categoryRepo.findAll();
        List<Category> list = AllCategory.stream().filter(element -> element.getActive() == true).toList();
        List<ViewCategoryDto> finalCategoryList = list.stream().map(element -> new ViewCategoryDto(element.getId(),
                element.getName(), element.getDescription(), element.getActive(), element.getCreated_at(), element.getUpdated_at())).toList();
        return finalCategoryList;
    }

    @Override
    public ViewCategoryDto categoryByID(Long id) {
        Category category = categoryRepo.findById(id).orElseThrow(() -> new CategoryNotFoundException("Category not found"));
        return modelMapper.map(category, ViewCategoryDto.class);
    }

    @Override
    public UpdateCategoryDto updateCategory(Long id, UpdateCategoryDto updateCategoryDto) {
        Category category = categoryRepo.findById(id).orElseThrow(() -> new CategoryNotFoundException("Category not found"));
        if (updateCategoryDto.getName() != null) {
            category.setName(updateCategoryDto.getName());
        }
        if (updateCategoryDto.getDescription() != null) {
            category.setDescription(updateCategoryDto.getDescription());
        }
        category.setUpdated_at(LocalDateTime.now());
        categoryRepo.save(category);
        return modelMapper.map(category, UpdateCategoryDto.class);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryRepo.findById(id).orElseThrow(() -> new CategoryNotFoundException("Category not found"));
        List<Product> products = category.getProducts();
        if (products != null &&!products.isEmpty()) {
            throw new DuplicateRequestException("Category still contains products");
        }
        categoryRepo.delete(category);
    }
}