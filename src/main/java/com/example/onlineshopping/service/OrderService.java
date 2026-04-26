package com.example.onlineshopping.service;

import com.example.onlineshopping.model.CartItem;
import com.example.onlineshopping.model.Order;
import com.example.onlineshopping.model.OrderItem;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final CartService cartService;
    private final ProductService productService;
    private final AtomicLong orderIdSequence = new AtomicLong(5000);
    private final Map<String, List<Order>> ordersByUser = new ConcurrentHashMap<>();

    public OrderService(CartService cartService, ProductService productService) {
        this.cartService = cartService;
        this.productService = productService;
    }

    public Order placeOrder(String username) {
        List<CartItem> cartItems = cartService.getCart(username);
        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }

        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0.0;
        for (CartItem item : cartItems) {
            productService.reduceStock(item.getProduct().getId(), item.getQuantity());
            orderItems.add(new OrderItem(
                    item.getProduct().getId(),
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getProduct().getPrice()));
            total += item.getQuantity() * item.getProduct().getPrice();
        }

        Order order = new Order(
                orderIdSequence.incrementAndGet(),
                username,
                orderItems,
                total,
                Instant.now());

        ordersByUser.computeIfAbsent(username, k -> new ArrayList<>()).add(order);
        cartService.clear(username);
        return order;
    }

    public List<Order> getOrders(String username) {
        return ordersByUser.getOrDefault(username, List.of());
    }
}
