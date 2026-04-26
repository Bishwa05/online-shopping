package com.example.onlineshopping.model;

import java.time.Instant;
import java.util.List;

public class Order {
    private Long id;
    private String username;
    private List<OrderItem> items;
    private double totalAmount;
    private Instant createdAt;

    public Order() {
    }

    public Order(Long id, String username, List<OrderItem> items, double totalAmount, Instant createdAt) {
        this.id = id;
        this.username = username;
        this.items = items;
        this.totalAmount = totalAmount;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
