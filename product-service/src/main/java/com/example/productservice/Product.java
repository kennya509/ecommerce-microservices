package com.example.productservice;

import java.util.UUID;

public class Product {
    private UUID id;
    private String name;
    private double price;

    public Product(String name, double price) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.price = price;
        System.out.println("Created product: " + name + " (ID: " + id + ")");
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}
