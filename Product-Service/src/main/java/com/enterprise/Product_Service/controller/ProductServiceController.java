package com.enterprise.Product_Service.controller;

import com.enterprise.Product_Service.dto.*;
import com.enterprise.Product_Service.exception.DuplicateRequestException;
import com.enterprise.Product_Service.model.ApiResponse;
import com.enterprise.Product_Service.service.CategoryService;
import com.enterprise.Product_Service.service.ProductService;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.zip.DataFormatException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ProductServiceController {
    private final ProductService productService;
    private final CategoryService categoryService;


    @PostMapping("/products")
    public ResponseEntity<ApiResponse<AddProductDto>> addProduct(@Valid @RequestBody AddProductDto addProductDto) {
        AddProductDto newProduct = productService.addProduct(addProductDto);
        ApiResponse<AddProductDto> response = new ApiResponse<>(HttpStatus.CREATED.value(), "Successfully add product", newProduct);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PostMapping("/categories")
    public ResponseEntity<ApiResponse<AddCategoryDto>> addCategory(@Valid @RequestBody AddCategoryDto addCategoryDto) {
        AddCategoryDto newCategory = categoryService.addCategory(addCategoryDto);
        ApiResponse<AddCategoryDto> response = new ApiResponse<>(HttpStatus.CREATED.value(), "Successfully add Category", newCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/products")
    public ResponseEntity<ApiResponse<List<ViewProductDto>>> viewProduct() {
        List<ViewProductDto> productLstInDb = productService.viewProduct();
        ApiResponse<List<ViewProductDto>> response = new ApiResponse<>(HttpStatus.OK.value(), "successfully products obtains ", productLstInDb);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ApiResponse<ViewProductByIdDto>> viewProductById(@PathVariable Long id) {
        ViewProductByIdDto product = productService.viewProductById(id);
        ApiResponse<ViewProductByIdDto> response = new ApiResponse<>(HttpStatus.OK.value(), "Successfully product obtain by id", product);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ApiResponse<UpdateProductDto>> updateProduct(@PathVariable Long id, @RequestBody UpdateProductDto updateProductDto) {
        UpdateProductDto updatedProduct = productService.updateProduct(id, updateProductDto);
        ApiResponse<UpdateProductDto> response = new ApiResponse<>(HttpStatus.OK.value(), "The Product Updated", updatedProduct);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id) {
        Void deleteProduct = productService.deleteTheProduct(id);
        ApiResponse<Void> response = new ApiResponse<>(HttpStatus.NO_CONTENT.value(), "delete the Product successfully", deleteProduct);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }

    @GetMapping("/productss")
    public ResponseEntity<ApiResponse<List<ViewProductByCategory>>> retrieveProductsByCategory(@RequestParam Long categoryId) {
        List<ViewProductByCategory> productByCategory = productService.retrieveProductsByCategory(categoryId);
        ApiResponse<List<ViewProductByCategory>> response = new ApiResponse<>(HttpStatus.OK.value(), "Retrieve products by category", productByCategory);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<ViewCategoryDto>>> retrieveAllCategories() {
        List<ViewCategoryDto> categoryDtoList = categoryService.retrieveAllCategories();
        ApiResponse<List<ViewCategoryDto>> response = new ApiResponse<>(HttpStatus.OK.value(), "Retrieve All Categories successfully", categoryDtoList);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/categories/{id}")
    public ResponseEntity<ApiResponse<ViewCategoryDto>> categoryByID(@PathVariable Long id) {
        ViewCategoryDto category = categoryService.categoryByID(id);
        ApiResponse<ViewCategoryDto> response = new ApiResponse<>(HttpStatus.OK.value(), "successfully retrieve the Category by Id", category);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/categories/{id}")
    public ResponseEntity<ApiResponse<UpdateCategoryDto>> updateCategory(@PathVariable Long id, @Valid @RequestBody UpdateCategoryDto updateCategoryDto) {
        UpdateCategoryDto updateCategory = categoryService.updateCategory(id, updateCategoryDto);
        ApiResponse<UpdateCategoryDto> response = new ApiResponse<>(HttpStatus.OK.value(), "Successfully retrieve category", updateCategory);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("categories/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable Long id) {
         categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }


}
