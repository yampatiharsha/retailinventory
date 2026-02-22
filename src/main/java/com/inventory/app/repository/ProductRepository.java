package com.inventory.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventory.app.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}