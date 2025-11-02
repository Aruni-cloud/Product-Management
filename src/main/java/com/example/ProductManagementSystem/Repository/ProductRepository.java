package com.example.ProductManagementSystem.Repository;

import com.example.ProductManagementSystem.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryIgnoreCase(String category);

    Optional<Product> findByProductNameIgnoreCase(String productName);
}