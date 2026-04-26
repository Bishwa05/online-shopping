package com.example.onlineshopping.service;

import com.example.onlineshopping.model.CartItem;
import com.example.onlineshopping.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CartService {

    private final ProductService productService;
    private final Map<String, Map<Long, Integer>> carts = new ConcurrentHashMap<>();

    public CartService(ProductService productService) {
        this.productService = productService;
    }

    public List<CartItem> getCart(String username) {
        Map<Long, Integer> quantities = carts.getOrDefault(username, Map.of());
        List<CartItem> items = new ArrayList<>();
        quantities.forEach((productId, quantity) -> {
            Product product = productService.findById(productId);
            items.add(new CartItem(product, quantity));
        });
        return items;
    }

    public List<CartItem> addItem(String username, Long productId, int quantity) {
        productService.findById(productId);
        Map<Long, Integer> userCart = carts.computeIfAbsent(username, key -> new ConcurrentHashMap<>());
        userCart.merge(productId, quantity, Integer::sum);
        return getCart(username);
    }

    public List<CartItem> removeItem(String username, Long productId) {
        Map<Long, Integer> userCart = carts.get(username);
        if (userCart != null) {
            userCart.remove(productId);
        }
        return getCart(username);
    }

    public List<CartItem> clear(String username) {
        carts.remove(username);
        return List.of();
    }
}
