package com.enterprise.Cart._Service.repo;

import com.enterprise.Cart._Service.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepo extends JpaRepository<CartItem,Long> {
        CartItem findByProductId(Long productId);

}
