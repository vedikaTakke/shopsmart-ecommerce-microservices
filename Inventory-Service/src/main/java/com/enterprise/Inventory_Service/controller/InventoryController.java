package com.enterprise.Inventory_Service.controller;

import com.enterprise.Inventory_Service.dto.*;
import com.enterprise.Inventory_Service.model.ApiResponse;
import com.enterprise.Inventory_Service.service.InventoryService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@Log
public class InventoryController {
    private final InventoryService inventoryService;

    @PostMapping("/inventory")
    public ResponseEntity<ApiResponse<InventoryResponseDto>> createInventory(@RequestBody CreateInventoryDto createInventoryDto) {
        InventoryResponseDto inventoryCreated = inventoryService.createInventory(createInventoryDto);
        ApiResponse<InventoryResponseDto> response = new ApiResponse<>(HttpStatus.CREATED.value(), "Successfully created inventory", inventoryCreated);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/inventory/{productId}")
    public ResponseEntity<ApiResponse<RetrieveInventoryDto>> retrieveProduct(@PathVariable Long productId) {
        log.info("InventoryController.retrieveProduct");
        RetrieveInventoryDto retrieveProduct = inventoryService.retrieveProduct(productId);
        ApiResponse<RetrieveInventoryDto> response = new ApiResponse<>(HttpStatus.OK.value(), "successfully retrieve product from inventory", retrieveProduct);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/inventory")
    public ResponseEntity<ApiResponse<List<RetrieveInventoryDto>>> retrieveProducts() {
        List<RetrieveInventoryDto> retrieveInventoryProducts = inventoryService.retrieveProducts();
        ApiResponse<List<RetrieveInventoryDto>> response = new ApiResponse<>(HttpStatus.OK.value(), "successfully retrieve products from inventory", retrieveInventoryProducts);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/inventoryupdate/{productId}")
    public ResponseEntity<ApiResponse<UpdatedQuantityDto>> updateStockQuantity(@PathVariable Long productId, @RequestBody QuantityDto quantity) {
        UpdatedQuantityDto updatedQuantity = inventoryService.updateStockQuantity(productId, quantity);
        ApiResponse<UpdatedQuantityDto> response = new ApiResponse<>(HttpStatus.OK.value(), "Quantity is Updated", updatedQuantity);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/inventoryavailability/{productId}")
    public ResponseEntity<ApiResponse<AvailabilityOfQuantityDto>> checkAvailability(@PathVariable Long productId,
                                                                                    @RequestParam Integer requestedQuantity)

    {
        AvailabilityOfQuantityDto availabilityOfProduct = inventoryService.checkAvailability(productId,requestedQuantity);
        ApiResponse<AvailabilityOfQuantityDto> response = new ApiResponse<>(HttpStatus.OK.value(), "valid check", availabilityOfProduct);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @PostMapping("/inventorydeduct/{productId}")
    public ResponseEntity<ApiResponse<DeductStockDto>> deductStock(@PathVariable Long productId ,@RequestBody QuantityDto quantityDto){
        DeductStockDto deductStock = inventoryService.deductStock(productId ,quantityDto);
        ApiResponse<DeductStockDto>response = new ApiResponse<>(HttpStatus.OK.value(), "Deduct successfully",deductStock);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


}
