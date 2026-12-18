package com.enterprise.Product_Service.service;

import com.enterprise.Product_Service.dto.*;
import com.enterprise.Product_Service.entity.Category;
import com.enterprise.Product_Service.entity.Product;
import com.enterprise.Product_Service.exception.CategoryNotFoundException;
import com.enterprise.Product_Service.exception.ProductNotFoundException;
import com.enterprise.Product_Service.repo.CategoryRepo;
import com.enterprise.Product_Service.repo.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static java.lang.Boolean.TRUE;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ModelMapper modelMapper;
    private final ProductRepo productRepo;
    private final CategoryRepo categoryRepo;

    @Override
    public AddProductDto addProduct(AddProductDto addProductDto) {
        Category categoryFromDb = categoryRepo.findById(addProductDto.getCategoryId()).orElseThrow(
                () -> new CategoryNotFoundException("Category not found"));
        Product newProduct = modelMapper.map(addProductDto, Product.class);
        Product product = new Product(newProduct.getName(),
                newProduct.getDescription(), newProduct.getPrice(), newProduct.getImage_url(), TRUE, LocalDateTime.now(), null, categoryFromDb);
        productRepo.save(product);
        return modelMapper.map(product, AddProductDto.class);
    }

    @Override
    public List<ViewProductDto> viewProduct() {
        List<Product> productList = productRepo.findAll();
        List<Product> filterActiveProduct = productList.stream().filter(element -> element.getActive() == true).toList();
        return filterActiveProduct.stream().map(element -> new ViewProductDto(element.getId(), element.getName(),
                element.getDescription(), element.getPrice(), element.getCategory().getId(), element.getCategory().getName(), element.getImage_url())).toList();
    }

    @Override
    public ViewProductByIdDto viewProductById(Long id) {
        Product product = productRepo.findById(id).orElseThrow(() -> new ProductNotFoundException("Product Not Found"));
        ViewProductByIdDto productByIdDto = modelMapper.map(product, ViewProductByIdDto.class);

        ViewProductByIdDto productByIdDto1 = new ViewProductByIdDto(productByIdDto.getId(), productByIdDto.getName(), productByIdDto.getDescription(), productByIdDto.getPrice(),
                productByIdDto.getImage_url(), productByIdDto.getActive(),
                productByIdDto.getCreated_at(), productByIdDto.getUpdated_at(), productByIdDto.getCategory());
        return productByIdDto1;


    }

    @Override
    public UpdateProductDto updateProduct(Long id, UpdateProductDto updateProductDto) {
        Product product = productRepo.findById(id).orElseThrow(() -> new ProductNotFoundException("Product Not Found"));
        // such as name, description, price, category ID and image URL.
        if (updateProductDto.getName() != null) {
            product.setName(updateProductDto.getName());
        }
        if (updateProductDto.getDescription() != null) {
            product.setDescription(updateProductDto.getDescription());
        }
        if (updateProductDto.getPrice() != null) {
            product.setPrice(updateProductDto.getPrice());
        }
        if (updateProductDto.getCategoryId() != null) {
            Long categoryId = updateProductDto.getCategoryId();
            Category category = categoryRepo.findById(categoryId).orElseThrow(() -> new CategoryNotFoundException("Category not found"));
            product.setCategory(category);
        }
        if (updateProductDto.getImage_url() != null) {
            product.setImage_url(updateProductDto.getImage_url());
        }
        LocalDateTime date = LocalDateTime.now();
        product.setUpdated_at(date);
        productRepo.save(product);
        return modelMapper.map(product, UpdateProductDto.class);
    }

    @Override
    public Void deleteTheProduct(Long id) {
        Product product = productRepo.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found "));
        productRepo.delete(product);
        return null;
    }

    @Override
    public List<ViewProductByCategory> retrieveProductsByCategory(Long categoryId) {
        Category category = categoryRepo.findById(categoryId).orElseThrow(() -> new CategoryNotFoundException("Category not found"));
        CategoryDto categoryDto = modelMapper.map(category, CategoryDto.class);
        List<Product> products = category.getProducts();
        List<Product> ActiveProductList = products.stream().filter(product -> product.getActive() == true).toList();
        List<ViewProductByCategory> finalListOfPRoductInBelongToCategory = ActiveProductList.stream().map(element -> new ViewProductByCategory(categoryDto, element.getId(), element.getName(), element.getDescription(), element.getPrice(),
                element.getImage_url(), element.getActive(), element.getCreated_at(), element.getUpdated_at())).toList();
        return finalListOfPRoductInBelongToCategory;
    }
}
