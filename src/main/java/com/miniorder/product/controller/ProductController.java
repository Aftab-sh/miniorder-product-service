package com.miniorder.product.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.miniorder.product.dto.ProductRequest;
import com.miniorder.product.dto.ProductResponse;
import com.miniorder.product.dto.StockResponse;
import com.miniorder.product.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Add Product
    @PostMapping
    public ResponseEntity<ProductResponse> addProduct(
            @Valid @RequestBody ProductRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(productService.addProduct(request));
    }

    // Get All Products
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {

        return ResponseEntity.ok(
                productService.getAllProducts()
        );
    }

    // Get Product By ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                productService.getProductById(id)
        );
    }

    // Update Product
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request) {

        return ResponseEntity.ok(
                productService.updateProduct(id, request)
        );
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable Long id) {

        productService.deleteProduct(id);

        return ResponseEntity.noContent().build();
    }

    // Check Stock
    @GetMapping("/{id}/stock")
    public ResponseEntity<StockResponse> checkStock(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                productService.checkStock(id)
        );
    }
    
    
    @PutMapping("/{id}/decrease-stock")
    public ResponseEntity<String> decreaseStock(
            @PathVariable Long id,
            @RequestParam Integer quantity) {

        productService.decreaseStock(id, quantity);

        return ResponseEntity.ok(
                "Stock decreased successfully"
        );
    }
    
    @PutMapping("/{id}/increase-stock")
    public ResponseEntity<String> increaseStock(
            @PathVariable Long id,
            @RequestParam Integer quantity) {

        productService.increaseStock(id, quantity);

        return ResponseEntity.ok(
                "Stock increased successfully"
        );
    }
}