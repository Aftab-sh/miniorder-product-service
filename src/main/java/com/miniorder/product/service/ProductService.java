package com.miniorder.product.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.miniorder.product.dto.ProductRequest;
import com.miniorder.product.dto.ProductResponse;
import com.miniorder.product.dto.StockResponse;
import com.miniorder.product.entity.Product;
import com.miniorder.product.exception.ResourceNotFoundException;
import com.miniorder.product.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Add Product
    public ProductResponse addProduct(ProductRequest request) {

        Product product = new Product();

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setCategory(request.getCategory());

        Product savedProduct = productRepository.save(product);

        return mapToResponse(savedProduct);
    }

    // Get All Products
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Product By ID
    public ProductResponse getProductById(Long id) {

        Product product = findProduct(id);

        return mapToResponse(product);
    }

    // Update Product
    @Transactional
    public ProductResponse updateProduct(
            Long id, ProductRequest request) {

        Product product = findProduct(id);

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setCategory(request.getCategory());

        Product updatedProduct = productRepository.save(product);

        return mapToResponse(updatedProduct);
    }

    // Delete Product
    public void deleteProduct(Long id) {

        Product product = findProduct(id);

        productRepository.delete(product);
    }

    // Check Stock
    public StockResponse checkStock(Long id) {

        Product product = findProduct(id);

        return new StockResponse(
                product.getId(),
                product.getStockQuantity()
        );
    }

    // Find Product
    private Product findProduct(Long id) {

        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with ID: " + id
                        )
                );
    }

    // Convert Entity to DTO
    private ProductResponse mapToResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStockQuantity(),
                product.getCategory()
        );
    }
    
    
    
    
    @Transactional
    public void decreaseStock(Long productId, Integer quantity) {

        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException(
                    "Product not found with id: " + productId
            );
        }

        int updatedRows = productRepository.decreaseStock(
                productId,
                quantity
        );

        if (updatedRows == 0) {
            throw new IllegalArgumentException(
                    "Insufficient stock for product ID: " + productId
            );
        }
    }
    
    
    @Transactional
    public void increaseStock(Long productId, Integer quantity) {

        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException(
                    "Product not found with id: " + productId
            );
        }

        productRepository.increaseStock(productId, quantity);
    }
}