package com.enterprise.Inventory_Service.service;

import com.enterprise.Inventory_Service.dto.*;
import jakarta.validation.constraints.Min;

import java.util.List;

public interface InventoryService {

    InventoryResponseDto createInventory(CreateInventoryDto createInventoryDto);

    RetrieveInventoryDto retrieveProduct(Long productId);

    List<RetrieveInventoryDto> retrieveProducts();

    UpdatedQuantityDto updateStockQuantity(Long productId, QuantityDto quantity);


    AvailabilityOfQuantityDto checkAvailability(Long productId,
                                                 Integer requestedQuantity);

    DeductStockDto deductStock(Long productId, QuantityDto quantityDto);
}
