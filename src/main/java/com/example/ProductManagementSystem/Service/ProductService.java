package com.example.ProductManagementSystem.Service;

import com.example.ProductManagementSystem.DTO.ProductDTO;
import com.example.ProductManagementSystem.model.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(ProductDTO productDTO);
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(String category);
    boolean deleteProductByName(String name);
}