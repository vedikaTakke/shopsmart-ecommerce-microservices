package com.enterprise.Product_Service.repo;

import com.enterprise.Product_Service.entity.Category;
import com.enterprise.Product_Service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepo extends JpaRepository<Category ,Long> {
  Category findByName(String name);

}
