package com.example.orderservice;

import java.util.UUID;

public class GetProductResponse {
    private UUID id;
    private String name;
    private double price;

    public GetProductResponse(String name, double price) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.price = price;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}

