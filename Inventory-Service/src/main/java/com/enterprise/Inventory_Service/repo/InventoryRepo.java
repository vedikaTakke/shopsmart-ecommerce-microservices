package com.enterprise.Inventory_Service.repo;

import com.enterprise.Inventory_Service.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepo extends JpaRepository<Inventory, Long> {
   Inventory  findByProductId(Long productId);

}
