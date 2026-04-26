package com.example.onlineshopping.controller;

import com.example.onlineshopping.dto.AddToCartRequest;
import com.example.onlineshopping.model.CartItem;
import com.example.onlineshopping.model.Order;
import com.example.onlineshopping.service.CartService;
import com.example.onlineshopping.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartRestController {

    private final CartService cartService;
    private final OrderService orderService;

    public CartRestController(CartService cartService, OrderService orderService) {
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_shopping.read')")
    public List<CartItem> getCart(@AuthenticationPrincipal Jwt jwt) {
        return cartService.getCart(jwt.getSubject());
    }

    @PostMapping("/items")
    @PreAuthorize("hasAuthority('SCOPE_shopping.write')")
    public List<CartItem> addToCart(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody AddToCartRequest request) {
        return cartService.addItem(jwt.getSubject(), request.productId(), request.quantity());
    }

    @DeleteMapping("/items/{productId}")
    @PreAuthorize("hasAuthority('SCOPE_shopping.write')")
    public List<CartItem> removeFromCart(@AuthenticationPrincipal Jwt jwt, @PathVariable Long productId) {
        return cartService.removeItem(jwt.getSubject(), productId);
    }

    @PostMapping("/checkout")
    @PreAuthorize("hasAuthority('SCOPE_shopping.write')")
    public Order checkout(@AuthenticationPrincipal Jwt jwt) {
        return orderService.placeOrder(jwt.getSubject());
    }

    @GetMapping("/orders")
    @PreAuthorize("hasAuthority('SCOPE_shopping.read')")
    public List<Order> myOrders(@AuthenticationPrincipal Jwt jwt) {
        return orderService.getOrders(jwt.getSubject());
    }
}
