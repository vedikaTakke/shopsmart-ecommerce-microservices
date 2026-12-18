package com.enterprise.Product_Service.repo;

import com.enterprise.Product_Service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product,Long> {
    Product findByName(String name);

}
