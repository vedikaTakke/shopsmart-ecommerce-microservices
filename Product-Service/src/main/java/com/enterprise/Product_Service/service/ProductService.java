package com.enterprise.Product_Service.service;

import com.enterprise.Product_Service.dto.*;
import jakarta.validation.Valid;

import java.util.List;

public interface ProductService {
    AddProductDto addProduct(@Valid AddProductDto addProductDto);

    List<ViewProductDto> viewProduct();


    ViewProductByIdDto viewProductById(Long id);

    UpdateProductDto updateProduct(Long id,  UpdateProductDto updateProductDto);

    Void deleteTheProduct(Long id);

    List<ViewProductByCategory> retrieveProductsByCategory(Long categoryId);
}
