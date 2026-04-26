package com.example.onlineshopping.controller;

import com.example.onlineshopping.dto.ProductRequest;
import com.example.onlineshopping.model.CartItem;
import com.example.onlineshopping.model.Order;
import com.example.onlineshopping.model.Product;
import com.example.onlineshopping.service.CartService;
import com.example.onlineshopping.service.OrderService;
import com.example.onlineshopping.service.ProductService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ShoppingGraphqlController {

    private final ProductService productService;
    private final CartService cartService;
    private final OrderService orderService;

    public ShoppingGraphqlController(ProductService productService, CartService cartService, OrderService orderService) {
        this.productService = productService;
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @QueryMapping
    @PreAuthorize("hasAuthority('SCOPE_shopping.read')")
    public List<Product> products() {
        return productService.findAll();
    }

    @QueryMapping
    @PreAuthorize("hasAuthority('SCOPE_shopping.read')")
    public Product product(@Argument Long id) {
        return productService.findById(id);
    }

    @QueryMapping
    @PreAuthorize("hasAuthority('SCOPE_shopping.read')")
    public List<CartItem> myCart(@AuthenticationPrincipal Jwt jwt) {
        return cartService.getCart(jwt.getSubject());
    }

    @QueryMapping
    @PreAuthorize("hasAuthority('SCOPE_shopping.read')")
    public List<Order> myOrders(@AuthenticationPrincipal Jwt jwt) {
        return orderService.getOrders(jwt.getSubject());
    }

    @MutationMapping
    @PreAuthorize("hasAuthority('SCOPE_shopping.write')")
    public List<CartItem> addToCart(@AuthenticationPrincipal Jwt jwt, @Argument Long productId, @Argument int quantity) {
        return cartService.addItem(jwt.getSubject(), productId, quantity);
    }

    @MutationMapping
    @PreAuthorize("hasAuthority('SCOPE_shopping.write')")
    public List<CartItem> removeFromCart(@AuthenticationPrincipal Jwt jwt, @Argument Long productId) {
        return cartService.removeItem(jwt.getSubject(), productId);
    }

    @MutationMapping
    @PreAuthorize("hasAuthority('SCOPE_shopping.write')")
    public Order placeOrder(@AuthenticationPrincipal Jwt jwt) {
        return orderService.placeOrder(jwt.getSubject());
    }

    @MutationMapping
    @PreAuthorize("hasAuthority('SCOPE_shopping.write')")
    public Product createProduct(@Argument String name,
                                 @Argument String description,
                                 @Argument double price,
                                 @Argument int stock) {
        return productService.create(new ProductRequest(name, description, price, stock));
    }
}
