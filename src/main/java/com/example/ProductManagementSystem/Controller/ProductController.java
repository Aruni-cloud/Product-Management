package com.example.ProductManagementSystem.Controller;

import com.example.ProductManagementSystem.DTO.ProductDTO;
import com.example.ProductManagementSystem.model.Product;
import com.example.ProductManagementSystem.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService ProductService;

    // POST /products → Add new product
    @PostMapping
    public ResponseEntity<?> addProduct(@Valid @RequestBody ProductDTO productDTO) {
        Product savedProduct = ProductService.addProduct(productDTO);
        return ResponseEntity.ok(" Product added successfully: " + savedProduct.getProductName());
    }

    // GET /products → Retrieve all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(ProductService.getAllProducts());
    }

    // GET /products/category/{category} → Retrieve by category
    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        List<Product> products = ProductService.getProductsByCategory(category);
        if (products.isEmpty()) {
            return ResponseEntity.status(404).body("No products found for category: " + category);
        }
        return ResponseEntity.ok(products);
    }

    // DELETE /products/{name} → Delete by product name
    @DeleteMapping("/{name}")
    public ResponseEntity<?> deleteByName(@PathVariable String name) {
        boolean deleted = ProductService.deleteProductByName(name);
        if (deleted) {
            return ResponseEntity.ok("🗑️ Product deleted successfully: " + name);
        } else {
            return ResponseEntity.status(404).body("Product not found: " + name);
        }
    }
}