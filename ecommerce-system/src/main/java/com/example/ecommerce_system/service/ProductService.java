
package com.example.ecommerce_system.service;

import com.example.ecommerce_system.model.Product;
import com.example.ecommerce_system.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Create new product
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // Find product by id
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}
