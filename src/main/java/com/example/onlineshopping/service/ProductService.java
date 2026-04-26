package com.example.onlineshopping.service;

import com.example.onlineshopping.dto.ProductRequest;
import com.example.onlineshopping.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final Map<Long, Product> products = new ConcurrentHashMap<>();
    private final AtomicLong productIdSequence = new AtomicLong(1000);

    public ProductService() {
        create(new ProductRequest("Laptop", "14-inch lightweight business laptop", 999.99, 20));
        create(new ProductRequest("Headphones", "Noise cancelling over-ear headphones", 249.00, 50));
        create(new ProductRequest("Phone", "128GB 5G smartphone", 699.00, 35));
    }

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public Product findById(Long id) {
        Product product = products.get(id);
        if (product == null) {
            throw new NoSuchElementException("Product not found for id=" + id);
        }
        return product;
    }

    public Product create(ProductRequest request) {
        Long id = productIdSequence.incrementAndGet();
        Product product = new Product(id, request.name(), request.description(), request.price(), request.stock());
        products.put(id, product);
        return product;
    }

    public Product update(Long id, ProductRequest request) {
        Product existing = findById(id);
        existing.setName(request.name());
        existing.setDescription(request.description());
        existing.setPrice(request.price());
        existing.setStock(request.stock());
        return existing;
    }

    public void delete(Long id) {
        if (products.remove(id) == null) {
            throw new NoSuchElementException("Product not found for id=" + id);
        }
    }

    public void reduceStock(Long productId, int quantity) {
        Product product = findById(productId);
        if (product.getStock() < quantity) {
            throw new IllegalArgumentException("Insufficient stock for product id=" + productId);
        }
        product.setStock(product.getStock() - quantity);
    }
}
