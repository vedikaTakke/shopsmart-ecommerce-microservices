package com.enterprise.Product_Service.client;

import com.enterprise.Product_Service.dto.InventoryResponseDto;
import com.enterprise.Product_Service.entity.Product;
import com.enterprise.Product_Service.model.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class InventoryClient {
    private final RestClient restClient;

    public InventoryResponseDto getInventoryByProductId(Long productId) {
        ApiResponse<InventoryResponseDto> response = restClient.get()
                .uri("/api/inventory/{productId}", productId)
                .retrieve()
                .body(new ParameterizedTypeReference<ApiResponse<InventoryResponseDto>>() {
                });
        return response.getData();


    }

    public List<InventoryResponseDto> getInventoryByProduct(){
        ApiResponse<List<InventoryResponseDto>> response = restClient.get()
                .uri("/api/inventory")
                .retrieve()
                .body(new ParameterizedTypeReference<ApiResponse<List<InventoryResponseDto>>>() {
                });
        return response.getData();

    }



}
