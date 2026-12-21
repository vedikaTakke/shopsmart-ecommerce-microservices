package com.enterprise.Product_Service.service;

import com.enterprise.Product_Service.client.InventoryClient;
import com.enterprise.Product_Service.dto.*;
import com.enterprise.Product_Service.entity.Category;
import com.enterprise.Product_Service.entity.Product;
import com.enterprise.Product_Service.exception.CategoryNotFoundException;
import com.enterprise.Product_Service.exception.ProductNotFoundException;
import com.enterprise.Product_Service.repo.CategoryRepo;
import com.enterprise.Product_Service.repo.ProductRepo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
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
    private final InventoryClient inventoryClient;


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

        List<ViewProductDto> list = filterActiveProduct.stream().map(element -> {
                    InventoryResponseDto productId = getProductFromInventory(element.getId());
                    return ViewProductDto.builder()
                            .id(element.getId())
                            .name(element.getName())
                            .description(element.getDescription())
                            .price(element.getPrice())
                            .categoryId(element.getCategory().getId())
                            .categoryName(element.getCategory().getName())
                            .image_url(element.getImage_url())
                            .quantity(productId.getQuantity())
                            .stockStatus(productId.getStockStatus())
                            .build();
                }
        ).toList();
        return list;


    }

    public InventoryResponseDto getProductFromInventory(Long productid) {
        List<InventoryResponseDto> productIdFromInventory = inventoryClient.getInventoryByProduct();
        InventoryResponseDto result = productIdFromInventory.stream().filter(element ->
                element.getProductId().equals(productid)).findFirst().orElse(null);
        return result;
    }

    @Override
    public ViewProductByIdDto viewProductById(Long id) {
        Product product = productRepo.findById(id).orElseThrow(() -> new ProductNotFoundException("Product Not Found"));
        ViewProductByIdDto productByIdDto = modelMapper.map(product, ViewProductByIdDto.class);
        InventoryResponseDto productFromInventory = inventoryClient.getInventoryByProductId(id);
        ViewProductByIdDto productByIdDto1 = new ViewProductByIdDto(productByIdDto.getId(), productByIdDto.getName(),
                productByIdDto.getDescription(), productByIdDto.getPrice(),
                productByIdDto.getImage_url(), productByIdDto.getActive(),
                productByIdDto.getCreated_at(), productByIdDto.getUpdated_at(), productByIdDto.getCategory(), productFromInventory.getQuantity(), productFromInventory.getStockStatus());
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
        List<ViewProductByCategory> finalListOfPRoductInBelongToCategory = ActiveProductList.stream().map(element -> {
            InventoryResponseDto productFromInventory = inventoryClient.getInventoryByProductId(element.getId());
            return ViewProductByCategory.builder()
                    .categoryDto(categoryDto)
                    .id(element.getId())
                    .name(element.getName())
                    .description(element.getDescription())
                    .price(element.getPrice())
                    .image_url(element.getImage_url())
                    .active(element.getActive())
                    .created_at(element.getCreated_at())
                    .updated_at(element.getUpdated_at())
                    .quantity(productFromInventory.getQuantity())
                    .stockStatus(productFromInventory.getStockStatus())
                    .build();

        }).toList();
        return finalListOfPRoductInBelongToCategory;
    }
}
