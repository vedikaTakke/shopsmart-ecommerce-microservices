package com.enterprise.Cart._Service.client;

import com.enterprise.Cart._Service.dto.ProductResponseDto;
import com.enterprise.Cart._Service.dto.ViewProductResponseDto;
import com.enterprise.Cart._Service.model.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductClient {
    private final RestClient restClient;

    public ProductResponseDto getProductById(Long productId) {
        ApiResponse<ProductResponseDto> response = restClient.get()
                .uri("/api/products/{id}",productId)
                .retrieve()
                .body(new ParameterizedTypeReference<ApiResponse<ProductResponseDto>>() {
                });
        return response.getData();


    }

    public ViewProductResponseDto getProductId(Long productId){
        ApiResponse <ViewProductResponseDto> response =restClient.get()
                .uri("/api/products/{id}",productId)
                .retrieve()
                .body(new ParameterizedTypeReference<ApiResponse<ViewProductResponseDto>>() {
                });
        return response.getData();
    }

}
