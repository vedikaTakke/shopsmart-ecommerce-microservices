package com.enterprise.Inventory_Service.service;

import com.enterprise.Inventory_Service.dto.*;
import com.enterprise.Inventory_Service.entity.Inventory;
import com.enterprise.Inventory_Service.exception.BadRequestException;
import com.enterprise.Inventory_Service.exception.InsufficientStockException;
import com.enterprise.Inventory_Service.exception.InventoryFoundException;
import com.enterprise.Inventory_Service.exception.InventoryNotFoundException;
import com.enterprise.Inventory_Service.repo.InventoryRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {
    private final InventoryRepo inventoryRepo;
    private final ModelMapper modelMapper;
    private final ObjectMapper objectMapper;

    @Override
    public InventoryResponseDto createInventory(CreateInventoryDto createInventoryDto) {
        Inventory inventory = inventoryRepo.findByProductId(createInventoryDto.getProductId());
        if (inventory != null) {
            throw new InventoryFoundException("product already has an inventory record.");
        }
        if (createInventoryDto.getQuantity() < 0) {
            throw new BadRequestException("invalid input");
        }

        Inventory createInventoryInDb = Inventory.builder().productId(createInventoryDto.getProductId())
                .quantity(createInventoryDto.getQuantity())
                .created_at(LocalDateTime.now())
                .build();
//        Inventory createInventoryInDb = objectMapper.convertValue(createInventoryDto, Inventory.class);
        Inventory saveInDb = inventoryRepo.save(createInventoryInDb);
        //  return objectMapper.convertValue(saveInDb, InventoryResponseDto.class);
        return InventoryResponseDto.builder()
                .id(saveInDb.getId())
                .productId(saveInDb.getProductId())
                .quantity(saveInDb.getQuantity())
                .created_at(saveInDb.getCreated_at())
                .build();


    }

    @Override
    public RetrieveInventoryDto retrieveProduct(Long productId) {
        Inventory inventoryOfProduct = inventoryRepo.findByProductId(productId);
        if (inventoryOfProduct == null) {
            throw new InventoryNotFoundException("no inventory record exists for that product");
        }
        RetrieveInventoryDto result = RetrieveInventoryDto.builder()
                .productId(inventoryOfProduct.getProductId())
                .quantity(inventoryOfProduct.getQuantity())
                .stockStatus(inventoryOfProduct.getQuantity() > 0 ? "IN_STOCK" : "OUT_OF_STOCK")
                .build();
        return result;
    }

    @Override
    public List<RetrieveInventoryDto> retrieveProducts() {
        List<Inventory> allProductList = inventoryRepo.findAll();
        List<RetrieveInventoryDto> result = allProductList.stream().map(element -> RetrieveInventoryDto.builder()
                .productId(element.getProductId())
                .quantity(element.getQuantity())
                .stockStatus(element.getQuantity() > 0 ? "IN_STOCK" : "OUT_OF_STOCK")
                .build()).toList();
        return result;
    }

    @Override
    public UpdatedQuantityDto updateStockQuantity(Long productId, QuantityDto quantity) {
        Inventory productById = inventoryRepo.findByProductId(productId);
        if (productById == null) {
            throw new InventoryNotFoundException("the record does not exist.");
        }
        if (quantity.getQuantity() >= 0) {
            productById.setQuantity(quantity.getQuantity());
            productById.setUpdated_at(LocalDateTime.now());
            Inventory saveTheProductNewQuantity = inventoryRepo.save(productById);
            UpdatedQuantityDto updateQuantity = UpdatedQuantityDto.builder()
                    .id(saveTheProductNewQuantity.getId())
                    .productId(saveTheProductNewQuantity.getProductId())
                    .quantity(saveTheProductNewQuantity.getQuantity())
                    .created_at(saveTheProductNewQuantity.getCreated_at())
                    .updated_at(saveTheProductNewQuantity.getUpdated_at())
                    .build();
            return updateQuantity;
        } else {
            throw new InsufficientStockException("Invalid quantity");
        }

    }

    @Override
    public AvailabilityOfQuantityDto checkAvailability(Long productId, Integer requestedQuantity) {
        Inventory productById = inventoryRepo.findByProductId(productId);
        if (productById == null) {
            throw new InventoryNotFoundException("the record does not exist.");
        }
        if (requestedQuantity <= 0) {
            throw new BadRequestException("invalid requestedQuantity");
        }
        AvailabilityOfQuantityDto availability = AvailabilityOfQuantityDto.builder()
                .productId(productById.getProductId())
                .requestedQuantity(requestedQuantity)
                .availableQuantity(productById.getQuantity())
                .available(productById.getQuantity() >= requestedQuantity ? "true" : "false")
                .build();
        return availability;

    }

    @Override
    public DeductStockDto deductStock(Long productId, QuantityDto quantityDto) {
        Inventory inventory = inventoryRepo.findByProductId(productId);
        if (inventory == null) {
            throw new InventoryNotFoundException("missing inventory");
        }
        if (quantityDto.getQuantity() <= 0) {
            throw new BadRequestException(" invalid quantity");
        }
        if (inventory.getQuantity() - quantityDto.getQuantity() >= 0) {
            DeductStockDto stock = DeductStockDto.builder()
                    .productId(inventory.getProductId())
                    .deductedQuantity(quantityDto.getQuantity())
                    .remainingQuantity(inventory.getQuantity() - quantityDto.getQuantity())
                    .stockStatus(inventory.getQuantity() - quantityDto.getQuantity() > 0 ? "IN_STOCK" : "OUT_OF_STOCK")
                    .build();
            inventory.setQuantity(stock.getRemainingQuantity());
            inventoryRepo.save(inventory);
            return stock;
        } else {
            throw new InsufficientStockException("insufficient stock");
        }
    }


}
